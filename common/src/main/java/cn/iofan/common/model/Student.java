package cn.iofan.common.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

/**
 * 学生实体类
 */
@Data
public class Student {

    @TableId(value = "id",type = IdType.AUTO)
    private Long id;

    /**
     * 昵称
     */
    private String nickname;

    /**
     * 电子邮件
     */
    private String email;

    /**
     * 密码
     */
    private String password;

    /**
     * 年级
     */
    private String grade;

    /**
     * 专业id
     */
    private String majorId;

}
