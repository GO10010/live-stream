package cn.iofan.web.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "live")
public class LiveConfig {

    private String ip;
    private String port;
    private String materialFilePath;
}
