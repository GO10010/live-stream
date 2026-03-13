package cn.iofan.web.service;

import cn.iofan.common.model.Video;
import cn.iofan.web.config.VideoConfig;
import cn.iofan.web.dao.VideoDao;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.io.File;
import java.io.IOException;
import java.util.List;

@Service
public class VideoService {

    @Resource
    private VideoConfig videoConfig;

    @Resource
    private VideoDao videoDao;

    public void uploadVideo(MultipartFile uploadFile, String filename) {
        File file = new File(videoConfig.getFilepath() + "/" + filename);
        try {
            uploadFile.transferTo(file);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void deleteVideoById(String videoId) {
        Video video = videoDao.selectById(videoId);
        if (video == null) {
            return;
        }
        String filepath = videoConfig.getFilepath() + "/" + videoId + "." + video.getFileType();
        File file = new File(filepath);
        file.delete();
        videoDao.deleteById(videoId);
    }

    public List<Video> findByTeacherId(String teacherId) {
        QueryWrapper<Video> query = new QueryWrapper<>();
        query.eq("teacher_id", teacherId);
        return videoDao.selectList(query);
    }

    public List<Video> findAll() {
        return videoDao.selectList(null);
    }

    public List<Video> findByCourseId(String courseId) {
        QueryWrapper<Video> query = new QueryWrapper<>();
        query.eq("course_id", courseId);
        return videoDao.selectList(query);
    }

    public void save(Video video) {
        videoDao.insert(video);
    }

    public Video findById(String id) {
        return videoDao.selectById(id);
    }
}
