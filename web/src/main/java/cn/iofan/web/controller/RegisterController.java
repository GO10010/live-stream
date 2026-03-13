package cn.iofan.web.controller;


import cn.iofan.common.model.Major;
import cn.iofan.common.model.Student;
import cn.iofan.common.model.Teacher;
import cn.iofan.web.service.MajorService;
import cn.iofan.web.service.StudentService;
import cn.iofan.web.service.TeacherService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import javax.annotation.Resource;
import java.util.List;

/**
 * 注册
 */
@Controller
public class RegisterController {

    @Resource
    private StudentService studentService;

    @Resource
    private TeacherService teacherService;

    @Resource
    private MajorService majorService;

    @GetMapping("/register/{kind}")
    public String toRegisterPage(@PathVariable String kind, Model model) {
        switch (kind) {
            case "teacher":
                return "register-teacher";
            case "student":
                List<Major> majorList = majorService.findAll();
                model.addAttribute("majorList", majorList);
                return "register-student";
            default:
                return "redirect:/";
        }
    }

    @PostMapping("/register/student")
    public String registerStudent(Student student, Model model) {
        Student studentFromDB = studentService.findByNickName(student.getNickname());
        if (studentFromDB != null) {
            model.addAttribute("message", "该学员已经被注册");
            List<Major> majorList = majorService.findAll();
            model.addAttribute("majorList", majorList);
            return "/register-student";
        }
        studentService.save(student);
        return "redirect:/login";
    }

    @PostMapping("/register/teacher")
    public String registerTeacher(Teacher teacher, Model model) {
        Teacher teacherFromDB = teacherService.findByNickName(teacher.getNickname());
        if (teacherFromDB != null) {
            model.addAttribute("message", "该工号已经被注册");
            return "/register-teacher";
        }
        teacherService.save(teacher);
        return "redirect:/login";
    }
}
