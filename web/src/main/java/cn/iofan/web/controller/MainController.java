package cn.iofan.web.controller;

import cn.iofan.common.model.Carousel;
import cn.iofan.web.dao.CarouselDao;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import javax.annotation.Resource;
import java.util.List;

@Controller
public class MainController {

    @Resource
    private CarouselDao carouselDao;

    @GetMapping("/")
    public String main(Model model) {
        List<Carousel> carouselList = carouselDao.selectList(null);
        model.addAttribute("carouselList", carouselList);
        return "main";
    }

    @GetMapping("/teachers")
    public String toTeachersPage() {
        return "teachers";
    }
}
