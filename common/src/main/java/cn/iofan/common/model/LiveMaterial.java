package cn.iofan.common.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

/**
 * 直播资料实体类
 */
@Data
public class LiveMaterial {

    @TableId(value = "id",type = IdType.AUTO)
    private Long id;

    /**
     * 直播id
     */
    private Integer liveId;

    /**
     * 文件类型
     */
    private String fileType;
}
