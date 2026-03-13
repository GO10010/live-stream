package cn.iofan.web.service;

import cn.iofan.common.model.Major;
import cn.iofan.web.dao.MajorDao;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import java.util.List;

@Service
public class MajorService {

    @Resource
    private MajorDao majorDao;

    public List<Major> findAll() {
        return majorDao.selectList(null);
    }

    public Major findById(String id) {
        return majorDao.selectById(id);
    }
}
