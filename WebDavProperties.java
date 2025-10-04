package de.ff12.dienstbuch.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "ff12.sync")
public class WebDavProperties {
    private String url;
    private String username;
    private String password;
    private String adminPin;
}
