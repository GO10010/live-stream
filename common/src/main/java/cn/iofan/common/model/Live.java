package cn.iofan.common.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

/**
 * 直播教学实体类
 */
@Data
public class Live {

    @TableId(value = "id",type = IdType.AUTO)
    private Long id;

    /**
     * 老师id
     */
    private String teacherId;

    /**
     * 课程id
     */
    private String courseId;

    /**
     * 专业id
     */
    private String majorId;

    /**
     * 直播名
     */
    private String name;

    /**
     * 年级
     */
    private String grade;

    /**
     * 直播日期
     */
    @DateTimeFormat(pattern="yyyy-MM-dd")//页面写入数据库时格式化
    private Date date;

    /**
     * 开始时间
     */
    private String startTime;

    /**
     * 直播长度
     */
    private String length;
}
