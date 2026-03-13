package cn.iofan.web.service;

import cn.iofan.common.model.LiveMaterial;
import cn.iofan.web.config.LiveConfig;
import cn.iofan.web.dao.LiveMaterialDao;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.io.File;
import java.io.IOException;

@Service
public class LiveMaterialService {

    @Resource
    private LiveConfig liveConfig;

    @Resource
    private LiveMaterialDao liveMaterialDao;

    public LiveMaterial findById(String id) {
        return liveMaterialDao.selectById(id);
    }

    public LiveMaterial findByLiveId(String liveId) {
        QueryWrapper<LiveMaterial> query = new QueryWrapper<>();
        query.eq("live_id",liveId);
        return liveMaterialDao.selectOne(query);
    }

    public void save(LiveMaterial liveMaterial) {
        liveMaterialDao.insert(liveMaterial);
    }

    public void uploadFile(MultipartFile uploadFile, String filename) {
        File file = new File(liveConfig.getMaterialFilePath() + "/" + filename);
        try {
            uploadFile.transferTo(file);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void deleteById(String id) {
        LiveMaterial liveMaterial = liveMaterialDao.selectById(id);
        if (liveMaterial == null) {
            return;
        }
        liveMaterialDao.deleteById(id);
        String filepath = String.format("%s/%s.%s", liveConfig.getMaterialFilePath(), liveMaterial.getId(), liveMaterial.getFileType());
        File file = new File(filepath);
        file.delete();
    }
}