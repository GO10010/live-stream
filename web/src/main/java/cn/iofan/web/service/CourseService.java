package cn.iofan.web.service;


import cn.iofan.common.model.Course;
import cn.iofan.web.dao.CourseDao;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service
public class CourseService {

    @Resource
    private CourseDao courseDao;

    public List<Course> findAll() {
        return courseDao.selectList(null);
    }

    public Course findById(String courseId) {
        return courseDao.selectById(courseId);
    }
}