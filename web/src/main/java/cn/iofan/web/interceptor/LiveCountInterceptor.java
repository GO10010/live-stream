package cn.iofan.web.interceptor;

import cn.iofan.common.model.Live;
import cn.iofan.common.model.Student;
import cn.iofan.common.model.Teacher;
import cn.iofan.web.dao.LiveDao;
import cn.iofan.web.dao.StudentDao;
import cn.iofan.web.dao.TeacherDao;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.util.Date;

/**
 * 直播消息次数拦截器
 */
public class LiveCountInterceptor implements HandlerInterceptor {

    private LiveDao liveDao;
    private StudentDao studentDao;
    private TeacherDao teacherDao;

    public LiveCountInterceptor(LiveDao liveDao, StudentDao studentDao, TeacherDao teacherDao) {
        this.liveDao = liveDao;
        this.studentDao = studentDao;
        this.teacherDao = teacherDao;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        HttpSession session = request.getSession();
        Object loginUserIdObj = session.getAttribute("loginUserId");
        if (loginUserIdObj == null) {
            return true;
        }
        Date yesterday = new Date(System.currentTimeMillis() - 86400000);
        String loginUserId = loginUserIdObj.toString();
        String loginUserKind = session.getAttribute("loginUserKind").toString();
        Integer todayLiveCount = 0;

        switch (loginUserKind) {
            case "student":
                Student student = studentDao.selectById(loginUserId);
                if (student == null) {
                    break;
                }
                QueryWrapper<Live> query = new QueryWrapper<>();
                query.gt("date", yesterday);
                query.eq("major_id", student.getMajorId());
                query.eq("grade", student.getGrade());
                todayLiveCount = liveDao.selectCount(query);
                break;
            case "teacher":
                Teacher teacher = teacherDao.selectById(loginUserId);
                if (teacher == null) {
                    break;
                }
                QueryWrapper<Live> query2 = new QueryWrapper<>();
                query2.eq("teacher_id",teacher.getId());
                todayLiveCount = liveDao.selectCount(query2);
        }
        session.setAttribute("todayLiveCount", todayLiveCount);
        return true;
    }
}
