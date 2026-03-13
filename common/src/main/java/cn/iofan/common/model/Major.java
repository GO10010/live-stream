package cn.iofan.common.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

/**
 * 专业实体类
 */
@Data
public class Major {

    @TableId(value = "id",type = IdType.AUTO)
    private Long id;

    /**
     * 专业名
     */
    private String name;
}
