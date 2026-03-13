package cn.iofan.web;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@MapperScan({"cn.iofan.*.dao"})
@SpringBootApplication(scanBasePackages = {"cn.iofan.web", "cn.iofan.chat", "cn.iofan.white"})
public class ZhiboApplication {

    public static void main(String[] args) {
        SpringApplication.run(ZhiboApplication.class, args);
    }

}
