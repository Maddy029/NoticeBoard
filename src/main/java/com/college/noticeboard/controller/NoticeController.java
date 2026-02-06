package com.college.noticeboard.controller;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import com.college.noticeboard.service.NoticeService;
import com.college.noticeboard.dto.NoticeResponse;
import java.util.*;



@RestController
public class NoticeController {


    private final NoticeService noticeService; 

    public NoticeController(NoticeService noticeService){
        this.noticeService=noticeService;
    }

    

    @GetMapping("/hello")
    public String hello(){
        return noticeService.getWelcomeMessage();
    }

     @GetMapping("/notice")
     public NoticeResponse notice(){
        return noticeService.getSampleNotice();
     }

     @GetMapping("/notices")
     public List<NoticeResponse> notices(){
        return noticeService.getAllNotices();
     }

}
