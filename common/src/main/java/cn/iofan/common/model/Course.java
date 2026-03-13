package cn.iofan.common.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

/**
 * 课程实体类
 */
@Data
public class Course {

    @TableId(value = "id",type = IdType.AUTO)
    private Long id;

    /**
     * 课程名
     */
    private String name;
}
