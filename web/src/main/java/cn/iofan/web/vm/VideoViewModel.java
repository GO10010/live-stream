package cn.iofan.web.vm;

import cn.iofan.common.model.Course;
import cn.iofan.common.model.Teacher;
import cn.iofan.common.model.Video;
import cn.iofan.common.model.VideoMaterial;
import cn.iofan.web.service.CourseService;
import cn.iofan.web.service.TeacherService;
import cn.iofan.web.service.VideoMaterialService;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class VideoViewModel {
    private String id;
    private Teacher teacher;
    private Course course;
    private String name;
    private String grade;
    private String fileType;
    private VideoMaterial videoMaterial;

    public static VideoViewModel loadFromVideo(Video video, TeacherService teacherDao, CourseService courseService,
                                               VideoMaterialService videoMaterialService) {
        VideoViewModel videoVM = new VideoViewModel();
        videoVM.setId(String.valueOf(video.getId()));
        videoVM.setName(video.getName());
        videoVM.setGrade(video.getGrade());
        videoVM.setFileType(video.getFileType());

        Teacher teacher = teacherDao.findById(video.getTeacherId());
        videoVM.setTeacher(teacher);

        Course course = courseService.findById(video.getCourseId());
        videoVM.setCourse(course);

        VideoMaterial videoMaterial = videoMaterialService.findByVideoId(String.valueOf(video.getId()));
        videoVM.setVideoMaterial(videoMaterial);

        return videoVM;
    }

    public static List<VideoViewModel> loadFromVideoList(
            List<Video> videoList,
            TeacherService teacherService,
            CourseService courseService,
            VideoMaterialService videoMaterialService
    ) {
        List<VideoViewModel> videoViewModelList = new ArrayList<>(videoList.size());
        for (Video video : videoList) {
            VideoViewModel videoVM = VideoViewModel.loadFromVideo(
                    video,
                    teacherService,
                    courseService,
                    videoMaterialService
            );
            videoViewModelList.add(videoVM);
        }
        return videoViewModelList;
    }


}