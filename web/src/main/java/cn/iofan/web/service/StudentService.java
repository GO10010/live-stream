package cn.iofan.web.service;

import cn.iofan.common.model.Student;
import cn.iofan.web.config.SecurityConfig;
import cn.iofan.web.dao.StudentDao;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

import javax.annotation.Resource;

@Service
public class StudentService {

    @Resource
    private StudentDao studentDao;

    @Resource
    private SecurityConfig securityConfig;

    public Student findById(String id) {
        return studentDao.selectById(id);
    }

    public Student findByNickName(String nickname) {
        QueryWrapper<Student> query = new QueryWrapper<>();
        query.eq("nickname", nickname);
        return studentDao.selectOne(query);
    }

    public Student findByNicknameAndPassword(String nickname, String password) {
        password = DigestUtils.md5DigestAsHex((password + securityConfig.getMd5salt()).getBytes());

        QueryWrapper<Student> query = new QueryWrapper<>();
        query.eq("nickname", nickname);
        query.eq("password", password);
        return studentDao.selectOne(query);
    }


    public void save(Student student) {
        String password = DigestUtils.md5DigestAsHex((student.getPassword() + securityConfig.getMd5salt()).getBytes());
        student.setPassword(password);
        studentDao.insert(student);
    }
}