package cn.iofan.web.controller;

import cn.iofan.common.model.Live;
import cn.iofan.common.model.LiveMaterial;
import cn.iofan.common.model.Student;
import cn.iofan.common.utils.FileUtil;
import cn.iofan.web.config.LiveConfig;
import cn.iofan.web.service.*;
import cn.iofan.web.vm.LiveViewModel;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.util.List;
import java.util.Objects;

@Controller
public class LiveController {

    @Resource
    private LiveService liveService;

    @Resource
    private LiveConfig liveConfig;

    @Resource
    private TeacherService teacherService;

    @Resource
    private CourseService courseService;

    @Resource
    private MajorService majorService;

    @Resource
    private LiveMaterialService liveMaterialService;

    @Resource
    private StudentService studentService;

    @GetMapping("/live")
    public String toLiveListPage(Model model) {
        List<Live> liveList = liveService.findAll();
        List<LiveViewModel> liveVMList = LiveViewModel.loadFromLiveList(liveConfig.getIp(), liveList, teacherService, courseService, majorService, liveMaterialService);
        model.addAttribute("liveVMList", liveVMList);
        return "live-list";
    }

    /**
     * 直播详情页
     * 检测当前访问用户
     * 如果是学生是不是该直播的年级与课程
     */
    @GetMapping("/live/{teacherId}/{liveId}")
    public String toLiveWatchingPage(@PathVariable String teacherId, @PathVariable String liveId, Model model, HttpSession session) {

        //根据直播id取出详情
        Live live = liveService.findById(liveId);

        //如果直播不存在直接返回到直播列表
        if (live == null) {
            return "redirect:/live";
        }

        //从session中获取当前用户类型
        Object loginUserKindObj = session.getAttribute("loginUserKind");

        //如果类型为空，说明session过期或非法请求，直接返回到直播列表
        if (loginUserKindObj == null) {
            return "redirect:/live";
        }

        //如果是学生，检查该学生的年级与专业 是否等于 该直播针对的年级与专业， 如果相等说明是该直播的学生
        String loginUserId = session.getAttribute("loginUserId").toString();
        String loginUserKind = loginUserKindObj.toString();
        if ("student".equals(loginUserKind)) {
            Student student = studentService.findById(loginUserId);
            String grade = student.getGrade(); //年级
            String majorId = student.getMajorId(); //专业

            if (!grade.equals(live.getGrade()) || !majorId.equals(live.getMajorId())) {
                //如果年级或专业不一致，说明不是该直播的学生，不允许访问
                return "redirect:/live";
            }

        }

        String ip = liveConfig.getIp();

        LiveMaterial liveMaterial = liveMaterialService.findByLiveId(liveId);
        if (liveMaterial != null) {
            model.addAttribute("liveMaterial", liveMaterial);
        }

        //推流地址 将 当前用户的id 传过去，在回调处理鉴权 (可以使用token 或 jwt)
        String rtmpLivePath = "rtmp://" + ip + "/live/" + teacherId + "?uid=" + loginUserId + "&user_type=" + loginUserKind;
        model.addAttribute("rtmpLivePath", rtmpLivePath);
        model.addAttribute("myStream",  liveId);
        model.addAttribute("liveId", liveId);
        model.addAttribute("loginUserKind", loginUserKind);

        if ("teacher".equals(loginUserKind)) { //如果是老师
            return "live-watching-teacher";
        }else{
            return "live-watching";
        }

    }

    @PostMapping("/live")
    public String createLive(Live live, @RequestParam("liveMaterial") MultipartFile file, HttpSession session) {

        live.setTeacherId(session.getAttribute("loginUserId").toString());
        liveService.save(live);

        if (StringUtils.isEmpty(file.getOriginalFilename())) {
            return "redirect:/user";
        }

        LiveMaterial liveMaterial = new LiveMaterial();
        String[] split = Objects.requireNonNull(file.getOriginalFilename()).split("\\.");
        String fileType = split[split.length - 1];
        liveMaterial.setFileType(fileType);
        liveMaterial.setLiveId(live.getId().intValue());

        liveMaterialService.save(liveMaterial);
        liveMaterialService.uploadFile(file, liveMaterial.getId() + "." + fileType);
        return "redirect:/user";
    }

    @DeleteMapping("/live/{id}")
    public String deleteLiveById(@PathVariable String id) {
        liveService.deleteById(id);
        LiveMaterial liveMaterial = liveMaterialService.findByLiveId(id);
        if (liveMaterial != null) {
            liveMaterialService.deleteById(String.valueOf(liveMaterial.getId()));
        }
        return "redirect:/user";
    }

    @GetMapping("/live/material/{materialId}")
    public void downloadLiveMaterial(@PathVariable("materialId") String materialId, HttpServletResponse response) {
        LiveMaterial liveMaterial = liveMaterialService.findById(materialId);
        if (liveMaterial != null) {
            String filename = liveMaterial.getId() + "." + liveMaterial.getFileType();
            FileUtil.downloadLocalFile(filename, liveConfig.getMaterialFilePath() + "/" + filename, response);
        }
    }
}
