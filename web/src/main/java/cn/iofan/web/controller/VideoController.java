package cn.iofan.web.controller;

import cn.iofan.common.model.Course;
import cn.iofan.common.model.Student;
import cn.iofan.common.model.Video;
import cn.iofan.common.model.VideoMaterial;
import cn.iofan.common.utils.FileUtil;
import cn.iofan.web.config.VideoConfig;
import cn.iofan.web.service.*;
import cn.iofan.web.vm.VideoViewModel;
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
public class VideoController {

    @Resource
    private VideoService videoService;

    @Resource
    private VideoConfig videoConfig;

    @Resource
    private CourseService courseService;

    @Resource
    private TeacherService teacherService;

    @Resource
    private VideoMaterialService videoMaterialService;

    @Resource
    private StudentService studentService;

    @GetMapping("/video")
    public String toVideoListPage(Model model) {
        List<Video> videos = videoService.findAll();
        return toVideoListPage(model, videos);
    }

    @GetMapping("/video/course/{courseId}")
    public String toVideoListByCourseIdPage(@PathVariable String courseId, Model model) {
        return toVideoListPage(model, videoService.findByCourseId(courseId));
    }

    private String toVideoListPage(Model model, List<Video> videoList) {
        List<Course> courseList = courseService.findAll();
        model.addAttribute("courseList", courseList);
        List<VideoViewModel> videoVMList = VideoViewModel.loadFromVideoList(
                videoList,
                teacherService,
                courseService,
                videoMaterialService
        );
        model.addAttribute("videoVMList", videoVMList);
        return "video-list";
    }

    @PostMapping("/video/upload")
    public String upload(Video video, @RequestParam("videoFile") MultipartFile videoFile,
                         @RequestParam("videoMaterial") MultipartFile videoMaterialFile,
            HttpSession session) {

        String videoFilename = videoFile.getOriginalFilename();
        if (StringUtils.isEmpty(videoFilename)) {
            return "redirect:/user/upload-video";
        }

        // 视频后缀名
//        String[] split = videoFilename.split("\\.");
//        String videoFileType = split[split.length - 1];
        String videoFileType = FileUtil.getExt(videoFilename);

        // 只能解码 mp4 文件
        if (!"mp4".equals(videoFileType)) {
            return "redirect:/user/upload-video";
        }

        video.setTeacherId(session.getAttribute("loginUserId").toString());
        video.setFileType(videoFileType);
        videoService.save(video); //先保存得到video_id，再上传
        videoService.uploadVideo(videoFile, video.getId() + "." + video.getFileType());

        // 视频资料
        String materialFilename = videoMaterialFile.getOriginalFilename();
        if (StringUtils.isEmpty(materialFilename)) {
            return "redirect:/user/video-list";
        }
        VideoMaterial videoMaterial = new VideoMaterial();

        videoMaterial.setVideoId(video.getId().intValue());
        videoMaterial.setFileType(FileUtil.getExt(materialFilename));
        videoMaterialService.save(videoMaterial);//先保存得到video_material_id，再上传
        videoMaterialService.upload(videoMaterialFile, videoMaterial.getId() + "." + videoMaterial.getFileType());

        return "redirect:/user/video-list";
    }

    /**
     * 课程回放详情页
     * 检测当前访问用户
     * 如果是学生是不是该课程回放的年级与课程
     */
    @GetMapping("/video/{videoId}")
    public String videoWatching(@PathVariable String videoId, Model model, HttpSession session) {
        Video video = videoService.findById(videoId);
        if (video == null) {
            return "redirect:/video";
        }

        Object loginUserKindObj = session.getAttribute("loginUserKind");
        if (loginUserKindObj == null) {
            return "redirect:/video";
        }

        String loginUserKind = loginUserKindObj.toString();
        if ("student".equals(loginUserKind)) { //如果是学生
            String loginUserId = session.getAttribute("loginUserId").toString();
            Student student = studentService.findById(loginUserId);
            String grade = student.getGrade(); //年级
            String majorId = student.getMajorId(); //专业

            if (!grade.equals(video.getGrade()) || !majorId.equals(video.getMajorId())) {
                //如果年级或专业不一致，说明不是该课程回放的学生，不允许访问
                return "redirect:/video";
            }
        }

        VideoMaterial videoMaterial = videoMaterialService.findByVideoId(videoId);
        model.addAttribute("videoId", videoId);
        model.addAttribute("videoName", video.getId() + "." + video.getFileType());
        model.addAttribute("videoMaterial", videoMaterial);
        return "video-watching";
    }

    @DeleteMapping("/video/{videoId}")
    public String deleteVideo(@PathVariable String videoId) {
        videoService.deleteVideoById(videoId);
        VideoMaterial videoMaterial = videoMaterialService.findByVideoId(videoId);
        if (videoMaterial != null) {
            videoMaterialService.deleteById(String.valueOf(videoMaterial.getId()));
        }
        return "redirect:/user/video-list";
    }

    @GetMapping("/video/download/{filename}")
    public void download(@PathVariable String filename, HttpServletResponse response) {
        FileUtil.downloadLocalFile(filename, videoConfig.getFilepath() + "/" + filename, response);
    }

    @GetMapping("/video/material/{materialId}")
    public void downloadMaterial(@PathVariable String materialId, HttpServletResponse response) {
        VideoMaterial videoMaterial = videoMaterialService.findById(materialId);
        if(videoMaterial != null) {
            String filename = videoMaterial.getId() + "." + videoMaterial.getFileType();
            FileUtil.downloadLocalFile(filename, videoConfig.getMaterialFilePath() + "/" + filename, response);
        }
    }

}
