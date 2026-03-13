package cn.iofan.common.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

/**
 * 回放视频资料实体类
 */
@Data
public class VideoMaterial {

    @TableId(value = "id",type = IdType.AUTO)
    private Long id;

    /**
     * 回放视频id
     */
    private Integer videoId;

    /**
     * 文件类型
     */
    private String fileType;
}
