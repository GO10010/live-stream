package cn.iofan.web.controller;


import cn.iofan.common.model.Homework;
import cn.iofan.common.model.Student;
import cn.iofan.common.utils.FileUtil;
import cn.iofan.web.config.HomeworkConfig;
import cn.iofan.web.service.HomeworkService;
import cn.iofan.web.service.StudentService;
import cn.iofan.web.service.VideoService;
import cn.iofan.web.vm.HomeworkViewModel;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.util.List;


@Controller
public class HomeworkController {

    @Resource
    private HomeworkService homeworkService;

    @Resource
    private HomeworkConfig homeworkConfig;

    @Resource
    private StudentService studentService;

    @Resource
    private VideoService videoService;

    @PostMapping("/homework")
    public String uploadHomework(
            @RequestParam("homeworkFile") MultipartFile homeworkFile,
            @RequestParam("videoId") String videoId,
            HttpSession session
    ) {
        String filename = homeworkFile.getOriginalFilename();
        if (StringUtils.isEmpty(filename)) {
            return "redirect:/video/" + videoId;
        }

        String loginUserId = session.getAttribute("loginUserId").toString();
        Student student = studentService.findById(loginUserId);
        if (student == null) {
            return "redirect:/video/" + videoId;
        }

        // 如果重复提交作业，则删除旧的作业
        Homework homeworkFromDB = homeworkService.findByStudentIdAndVideoId(loginUserId, videoId);
        if (homeworkFromDB != null) {
            homeworkService.deleteById(homeworkFromDB.getId());
        }

        Homework homework = new Homework();
        homework.setComment("正在等待老师批改...");
        homework.setScore(.0);
        homework.setStudentId(loginUserId);
        homework.setVideoId(videoId);
        homework.setFileType(FileUtil.getExt(filename));
        homeworkService.save(homework, homeworkFile);
        return "redirect:/video/" + videoId;
    }

    @GetMapping("/homework/download/{id}")
    public void downloadHomeworkById(@PathVariable String id, HttpServletResponse response) {
        Homework homework = homeworkService.findById(id);
        if (homework != null) {
            String filename = homework.getId() + "." + homework.getFileType();
            FileUtil.downloadLocalFile(filename, homeworkConfig.getFilepath() + "/" + filename, response);
        }
    }

    @DeleteMapping("/homework/{id}")
    public String deleteById(@PathVariable String id) {
        homeworkService.deleteById(id);
        return "redirect:/user/homework";
    }

    @GetMapping("/homework/listByVideoId/{videoId}")
    public String toHomeworkListByVideoIdPage(@PathVariable String videoId, Model model) {
        List<Homework> homeworkList = homeworkService.listByVideoId(videoId);
        List<HomeworkViewModel> homeworkVMList = HomeworkViewModel.loadFromHomeworkList(
                homeworkList,
                studentService,
                videoService
        );
        model.addAttribute("homeworkVMList", homeworkVMList);
        return "homework-list";
    }

    @PostMapping("/homework/score/{id}")
    public String updateHomeworkScore(
            @PathVariable String id,
            @RequestParam("score") Double score
    ) {
        Homework homework = homeworkService.findById(id);
        if (homework == null) {
            return null;
        }
        homework.setScore(score);
        homeworkService.update(homework);
        return "redirect:/homework/listByVideoId/" + homework.getVideoId();
    }

    @PostMapping("/homework/comment/{id}")
    public String updateHomeworkComment(
            @PathVariable String id,
            @RequestParam("comment") String comment
    ) {
        Homework homework = homeworkService.findById(id);
        if (homework == null) {
            return null;
        }
        homework.setComment(comment);
        homeworkService.update(homework);
        return "redirect:/homework/listByVideoId/" + homework.getVideoId();
    }
}