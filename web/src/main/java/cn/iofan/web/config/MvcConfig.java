package cn.iofan.web.config;

import cn.iofan.web.dao.LiveDao;
import cn.iofan.web.dao.StudentDao;
import cn.iofan.web.dao.TeacherDao;
import cn.iofan.web.interceptor.LiveCountInterceptor;
import cn.iofan.web.interceptor.LoginInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import javax.annotation.Resource;

@Configuration
public class MvcConfig implements WebMvcConfigurer {

    @Resource
    private LiveDao liveDao;

    @Resource
    private StudentDao studentDao;

    @Resource
    private TeacherDao teacherDao;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new LoginInterceptor())
                .addPathPatterns("/**")
                .excludePathPatterns("/login", "/api/v1/**", "/register/**", "/css/**", "/js/**", "/img/**");
        registry.addInterceptor(new LiveCountInterceptor(liveDao, studentDao, teacherDao))
                .addPathPatterns("/**")
                .excludePathPatterns("/login", "/api/v1/**", "/register/**", "/css/**", "/js/**", "/img/**");
    }
}
