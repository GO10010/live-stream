package cn.iofan.web.service;

import cn.iofan.common.model.Teacher;
import cn.iofan.web.config.SecurityConfig;
import cn.iofan.web.dao.TeacherDao;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;
import javax.annotation.Resource;

@Service
public class TeacherService {

    @Resource
    private TeacherDao teacherDao;

    @Resource
    private SecurityConfig securityConfig;

    public Teacher findById(String id) {
        return teacherDao.selectById(id);
    }

    public Teacher findByNickName(String nickname) {
        QueryWrapper<Teacher> query = new QueryWrapper<>();
        query.eq("nickname", nickname);
        return teacherDao.selectOne(query);
    }

    public Teacher findByNicknameAndPassword(String nickname, String password) {
        password = DigestUtils.md5DigestAsHex((password + securityConfig.getMd5salt()).getBytes());

        QueryWrapper<Teacher> query = new QueryWrapper<>();
        query.eq("nickname", nickname);
        query.eq("password", password);
        return teacherDao.selectOne(query);
    }

    public void save(Teacher teacher) {
        String password = DigestUtils.md5DigestAsHex((teacher.getPassword() + securityConfig.getMd5salt()).getBytes());
        teacher.setPassword(password);
        teacherDao.insert(teacher);
    }
}
