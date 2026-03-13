package cn.iofan.web.vm;


import cn.iofan.common.model.*;
import cn.iofan.web.service.CourseService;
import cn.iofan.web.service.LiveMaterialService;
import cn.iofan.web.service.MajorService;
import cn.iofan.web.service.TeacherService;
import lombok.Data;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Data
public class LiveViewModel {
    private String id;
    private Teacher teacher;
    private Course course;
    private Major major;
    private String name;
    private String grade;
    private Date date;
    private String startTime;
    private String length;
    private String pushUrl; // 推流地址
    private LiveMaterial liveMaterial;

    public static LiveViewModel loadFromLive(String liveServerIp, Live live, TeacherService teacherService, CourseService courseService,
                                             MajorService majorService, LiveMaterialService liveMaterialService) {
        LiveViewModel liveVM = new LiveViewModel();

        liveVM.setId(String.valueOf(live.getId()));
        liveVM.setName(live.getName());
        liveVM.setGrade(live.getGrade());
        liveVM.setDate(live.getDate());
        liveVM.setStartTime(live.getStartTime());
        liveVM.setLength(live.getLength());

        Teacher teacher = teacherService.findById(live.getTeacherId());
        liveVM.setTeacher(teacher);

        liveVM.setPushUrl("rtmp://" + liveServerIp +"/live/" + teacher.getId());

        Course course = courseService.findById(live.getCourseId());
        liveVM.setCourse(course);

        Major major = majorService.findById(live.getMajorId());
        liveVM.setMajor(major);

        LiveMaterial liveMaterial = liveMaterialService.findByLiveId(String.valueOf(live.getId()));
        liveVM.setLiveMaterial(liveMaterial);

        return liveVM;
    }

    public static List<LiveViewModel> loadFromLiveList(String liveServerIp, List<Live> liveList, TeacherService teacherService,
            CourseService courseService, MajorService majorService, LiveMaterialService liveMaterialService) {
        List<LiveViewModel> liveVMList = new ArrayList<>(liveList.size());
        for (Live live : liveList) {
            LiveViewModel liveVM = LiveViewModel.loadFromLive(
                    liveServerIp,
                    live,
                    teacherService,
                    courseService,
                    majorService,
                    liveMaterialService
            );
            liveVMList.add(liveVM);
        }
        return liveVMList;
    }
}
