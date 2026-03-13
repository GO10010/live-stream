package cn.iofan.web.service;

import cn.iofan.common.model.Live;
import cn.iofan.web.dao.LiveDao;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

@Service
public class LiveService {

    @Resource
    private LiveDao liveDao;

    public List<Live> findAll() {
        return liveDao.selectList(null);
    }

    public Live findById(String id) {
        return liveDao.selectById(id);
    }

    public void save(Live live) {
        liveDao.insert(live);
    }

    public void deleteById(String id) {
        liveDao.deleteById(id);
    }

    public List<Live> findByDateAfterAndMajorIdAndGrade(Date lastDayDate, String majorId, String grade) {

        QueryWrapper<Live> query = new QueryWrapper<>();
        query.gt("date", lastDayDate);
        query.eq("major_id", majorId);
        query.eq("grade", grade);
        return liveDao.selectList(query);
    }

    public List<Live> findByTeacherId(String teacherId) {
        QueryWrapper<Live> query = new QueryWrapper<>();
        query.eq("teacher_id", teacherId);
        return liveDao.selectList(query);
    }
}
