package cn.iofan.web.service;

import cn.iofan.common.model.Homework;
import cn.iofan.web.config.HomeworkConfig;
import cn.iofan.web.dao.HomeworkDao;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.io.File;
import java.io.IOException;
import java.util.List;

@Service
public class HomeworkService {

    @Resource
    private HomeworkDao homeworkDao;

    @Resource
    private HomeworkConfig homeworkConfig;

    public Homework findById(String id) {
        return homeworkDao.selectById(id);
    }

    public Homework findByStudentIdAndVideoId(String studentId, String videoId) {
        QueryWrapper<Homework> query = new QueryWrapper<>();
        query.eq("student_id", studentId);
        query.eq("video_id", videoId);
        return homeworkDao.selectOne(query);
    }

    public List<Homework> listByStudentId(String studentId) {
        QueryWrapper<Homework> query = new QueryWrapper<>();
        query.eq("student_id", studentId);
        return homeworkDao.selectList(query);
    }

    public List<Homework> listByVideoId(String videoId) {
        QueryWrapper<Homework> query = new QueryWrapper<>();
        query.eq("video_id", videoId);
        return homeworkDao.selectList(query);
    }

    public void save(Homework homework, MultipartFile multipartFile) {

        //插入数据库，得到id
        homeworkDao.insert(homework);

        //将id与后缀拼接 例：1.pdf
        String filename = String.format("%s.%s", homework.getId(), homework.getFileType());

        //得到上传路径
        String filepath = homeworkConfig.getFilepath() + "/" + filename;
        try {
            //创建文件
            multipartFile.transferTo(new File(filepath));
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    public void update(Homework homework) {
        homeworkDao.updateById(homework);
    }

    public void deleteById(String id) {
        Homework homework = homeworkDao.selectById(id);
        if (homework == null) {
            return;
        }
        homeworkDao.deleteById(id);
        String filepath = homeworkConfig.getFilepath() + "/" + id + "." + homework.getFileType();
        new File(filepath).delete();
    }
}

