package cn.iofan.web.controller;


import cn.iofan.common.model.Student;
import cn.iofan.common.model.Teacher;
import cn.iofan.web.service.StudentService;
import cn.iofan.web.service.TeacherService;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

@RestController
@Slf4j
public class SrsCallController {

    @Resource
    private StudentService studentService;

    @Resource
    private TeacherService teacherService;

    /**
     * 鉴权只是查是否存在用户，存在就可以推流、拉流
     * @param data srs回调的数据 request={"action":"on_publish","client_id":919,"ip":"1.95.148.75","vhost":"__defaultVhost__","app":"live/1","tcUrl":"rtmp://49.233.175.25/live/1","stream":"1","param":""}
     * @return 0 成功 非0 失败
     */
    @RequestMapping("/api/v1/test")
    public String auth(@RequestBody CallBackRequestData data){
        if (data != null){
            log.info("------data------:" + data);

            if ("on_connect".equals(data.getAction())) {
                log.info("连接---------" );
                //rtmp://49.233.175.25/live/1?uid=1&user_type=student
                String tcUrl = data.getTcUrl();
                String[] split = tcUrl.split("[?]");
                String[] params = split[1].split("&");
                String uidSplit = params[0]; //uid=1
                String userTypeSplit = params[1]; //user_type=student

                if (uidSplit == null || userTypeSplit == null) {
                    log.info("参数不能为空！");
                    return "1";
                }

                String[] split1 = uidSplit.split("=");
                String uid = split1[0];
                String uidValue = split1[1];

                String[] split2 = userTypeSplit.split("=");
                String userType = split2[0];
                String userTypeValue = split2[1];

                if (!"uid".equals(uid) || !"user_type".equals(userType)) {
                    log.info("参数不正确！");
                    return "1";
                }

                if ("student".equals(userTypeValue)) {
                    Student student = studentService.findById(uidValue);
                    if (student == null) {
                        log.info("学生不存在，返回失败！");
                        return "1";
                    }
                }

                if ("teacher".equals(userTypeValue)) {
                    Teacher teacher = teacherService.findById(uidValue);
                    if (teacher == null) {
                        log.info("教师不存在，返回失败！");
                        return "1";
                    }
                }

                return "0";
            } else if ("on_close".equals(data.getAction())) {
                log.info("关闭---------");
                return "0";
            } else if ("on_publish".equals(data.getAction())) {
                log.info("开始推流tcurl---------");
                return "0";
            } else if ("on_unpublish".equals(data.getAction())) {
                log.info("推流结束---------" );
                return  "0";
            } else if ("on_play".equals(data.getAction())) {
                log.info("开始播放---------" );
                return "0";
            } else if ("on_stop".equals(data.getAction())) {
                log.info("结束播放---------" );
                return "0";
            }

        }
        //其它情况，返回失败 非0 失败
        return "1";
    }

}


@Data
class CallBackRequestData{
    public String action;
    public Integer client_id;
    public String ip;
    public String vhost;
    public String app;
    public String tcUrl;
    public String stream;
}
