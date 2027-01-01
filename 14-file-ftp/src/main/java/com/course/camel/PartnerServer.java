package com.course.camel;

import java.io.File;
import java.util.List;
import org.apache.ftpserver.FtpServer;
import org.apache.ftpserver.FtpServerFactory;
import org.apache.ftpserver.listener.ListenerFactory;
import org.apache.ftpserver.usermanager.impl.BaseUser;
import org.apache.ftpserver.usermanager.impl.WritePermission;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/** A small FTP server on this computer. It plays the partner; its files are in data/partner. */
@Configuration
public class PartnerServer {

    @Bean(initMethod = "start", destroyMethod = "stop")
    FtpServer ftpServer(@Value("${partner.password}") String password) throws Exception {
        new File("data/partner").mkdirs();
        BaseUser user = new BaseUser();
        user.setName("shop");
        user.setPassword(password);
        user.setHomeDirectory("data/partner");
        user.setAuthorities(List.of(new WritePermission()));

        ListenerFactory listener = new ListenerFactory();
        listener.setServerAddress("localhost");
        listener.setPort(2121);

        FtpServerFactory factory = new FtpServerFactory();
        factory.getUserManager().save(user);
        factory.addListener("default", listener.createListener());
        return factory.createServer();
    }
}
