package cn.iofan.web.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "live.video")
public class VideoConfig {
    private String filepath;
    private String materialFilePath;

}