package cn.iofan.common.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

/**
 * 轮播图实体类
 */
@Data
public class Carousel {

    @TableId(value = "id",type = IdType.AUTO)
    private Long id;

    /**
     * 回放视频id
     */
    private String videoId;

    /**
     * 图片地址
     */
    private String imageName;
}
