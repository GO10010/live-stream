package cn.iofan.web.controller;

import cn.iofan.common.model.Student;
import cn.iofan.common.model.Teacher;
import cn.iofan.web.service.StudentService;
import cn.iofan.web.service.TeacherService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

@Controller
public class LoginController {

    @Resource
    private StudentService studentService;

    @Resource
    private TeacherService teacherService;

    @GetMapping("/login")
    public String toLoginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String login(String nickname, String password, String kind, HttpSession session, Model model
    ) {
        boolean loginResult;
        switch (kind) {
            case "student":
                loginResult = studentLogin(nickname, password, session);
                break;
            case "teacher":
                loginResult = teacherLogin(nickname, password, session);
                break;
            default:
                return "redirect:/";
        }
        if (!loginResult) {
            model.addAttribute("message", "登录失败，用户名或密码错误");
            return "/login";
        }
        session.setAttribute("loginUserKind", kind);
        return "redirect:/";
    }

    private boolean studentLogin(String nickname, String password, HttpSession session) {
        Student student = studentService.findByNicknameAndPassword(nickname, password);
        if (student == null) {
            return false;
        }
        session.setAttribute("loginUserId", student.getId());
        session.setAttribute("loginUserNickname", student.getNickname());
        return true;
    }

    private boolean teacherLogin(String nickname, String password, HttpSession session) {
        Teacher teacher = teacherService.findByNicknameAndPassword(nickname, password);
        if (teacher == null) {
            return false;
        }
        session.setAttribute("loginUserId", teacher.getId());
        session.setAttribute("loginUserNickname", teacher.getNickname());
        return true;
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}
