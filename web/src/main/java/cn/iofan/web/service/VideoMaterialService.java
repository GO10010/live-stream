package cn.iofan.web.service;

import cn.iofan.common.model.VideoMaterial;
import cn.iofan.web.config.VideoConfig;
import cn.iofan.web.dao.VideoMaterialDao;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.io.File;
import java.io.IOException;

@Service
public class VideoMaterialService {

    @Resource
    private VideoConfig videoConfig;

    @Resource
    private VideoMaterialDao videoMaterialDao;

    public VideoMaterial findById(String id) {
        return videoMaterialDao.selectById(id);
    }

    public VideoMaterial findByVideoId(String videoId) {
        QueryWrapper<VideoMaterial> query = new QueryWrapper<>();
        query.eq("video_id", videoId);
        return videoMaterialDao.selectOne(query);
    }

    public void save(VideoMaterial videoMaterial) {
        videoMaterialDao.insert(videoMaterial);
    }

    public void upload(MultipartFile multipartFile, String filename) {
        File file = new File(videoConfig.getMaterialFilePath() + "/" + filename);
        try {
            multipartFile.transferTo(file);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void deleteById(String materialId) {
        VideoMaterial videoMaterial = videoMaterialDao.selectById(materialId);
        if (videoMaterial == null) {
            return;
        }
        String filepath = videoConfig.getMaterialFilePath() + "/" + materialId + "." + videoMaterial.getFileType();
        File file = new File(filepath);
        file.delete();
        videoMaterialDao.deleteById(materialId);
    }
}
