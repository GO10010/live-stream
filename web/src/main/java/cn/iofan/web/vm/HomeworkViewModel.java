package cn.iofan.web.vm;


import cn.iofan.common.model.Homework;
import cn.iofan.common.model.Student;
import cn.iofan.common.model.Video;
import cn.iofan.web.service.StudentService;
import cn.iofan.web.service.VideoService;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class HomeworkViewModel {
    private String id;
    private Student student;
    private Video video;
    private Double score;
    private String comment;
    private String fileType;

    public static HomeworkViewModel loadFromHomework(Homework homework, StudentService studentService, VideoService videoService) {
        HomeworkViewModel homeworkVM = new HomeworkViewModel();
        homeworkVM.setId(homework.getId());
        homeworkVM.setScore(homework.getScore());
        homeworkVM.setComment(homework.getComment());
        homeworkVM.setFileType(homework.getFileType());

        Student student = studentService.findById(homework.getStudentId());
        homeworkVM.setStudent(student);

        Video video = videoService.findById(homework.getVideoId());
        homeworkVM.setVideo(video);

        return homeworkVM;
    }

    public static List<HomeworkViewModel> loadFromHomeworkList(List<Homework> homeworkList, StudentService studentService, VideoService videoService) {
        List<HomeworkViewModel> homeworkVMList = new ArrayList<>(homeworkList.size());
        for (Homework homework : homeworkList) {
            HomeworkViewModel homeworkVM = loadFromHomework(
                    homework,
                    studentService,
                    videoService
            );
            homeworkVMList.add(homeworkVM);
        }
        return homeworkVMList;
    }

}