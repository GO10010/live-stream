package cn.iofan.common.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

@Data
public class Video {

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
     * 视频回放名
     */
    private String name;

    /**
     * 年级
     */
    private String grade;

    /**
     * 文件类型
     */
    private String fileType;
}
