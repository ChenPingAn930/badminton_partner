package com.badminton.api.config;

import org.springframework.context.ApplicationListener;
import org.springframework.boot.web.servlet.context.ServletWebServerInitializedEvent;
import org.springframework.stereotype.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Tomcat 临时文件清理监听器
 */
@Component
public class TomcatTempFileCleaner implements ApplicationListener<ServletWebServerInitializedEvent> {
    
    private static final Logger log = LoggerFactory.getLogger(TomcatTempFileCleaner.class);
    
    @Override
    public void onApplicationEvent(ServletWebServerInitializedEvent event) {
        // 在应用启动时记录临时目录路径，方便排查问题
        String tempDir = System.getProperty("java.io.tmpdir");
        log.info("应用临时目录：{}", tempDir);
        log.info("Tomcat 临时文件将在应用关闭时由系统自动清理");
    }
}
