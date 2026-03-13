package cn.iofan.common.model;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

@Data
public class Homework {

    @TableId(value = "id",type = IdType.AUTO)
    private String id;

    /**
     * 学生id
     */
    private String studentId;

    /**
     * 视频回放id
     */
    private String videoId;

    /**
     * 成绩
     */
    private Double score;

    /**
     * 评价
     */
    private String comment;

    /**
     * 文件类型
     */
    private String fileType;
}
