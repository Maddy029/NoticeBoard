package com.college.noticeboard.service;
import org.springframework.stereotype.Service;
import com.college.noticeboard.dto.NoticeResponse;
import com.college.noticeboard.enums.NoticeCategory;

import java.util.*;
import java.time.LocalDate;
@Service
public class NoticeService {

NoticeResponse noticeResponse;

LocalDate today=LocalDate.now();


    public String getWelcomeMessage(){
        return "welcome to spring boot";
    }

    public NoticeResponse getSampleNotice(){
        noticeResponse=new NoticeResponse("Mid Semester Exams", NoticeCategory.EXAM,"Faculty",LocalDate.now(),LocalDate.of(2026,2,7));
        
        return noticeResponse;
    }

    public List<NoticeResponse> getAllNotices(){

        List<NoticeResponse> allNotices=new ArrayList<>();
        noticeResponse=new NoticeResponse("Mid Semester Exams",NoticeCategory.EVENT,"Faculty",LocalDate.now(),LocalDate.of(2026,2,7));
        
        LocalDate expiryDate=LocalDate.of(2026,2,7);
        if(checkExpiry(noticeResponse,expiryDate)){
            allNotices.add(noticeResponse);
        }
        
        noticeResponse=new NoticeResponse("Mid-2 Semester Exams",NoticeCategory.EVENT,"Faculty",LocalDate.now(),LocalDate.of(2026,2,7));

          expiryDate=LocalDate.of(2026,2,7);
        if(checkExpiry(noticeResponse,expiryDate)){
            allNotices.add(noticeResponse);
        }
        noticeResponse=new NoticeResponse("End Semester Exams",NoticeCategory.EXAM,"Faculty",LocalDate.now(),LocalDate.of(2026,2,7));

         expiryDate=LocalDate.of(2026,2,7);
        if(checkExpiry(noticeResponse,expiryDate)){
            allNotices.add(noticeResponse);
        }

        return allNotices;
    }

    public Boolean checkExpiry(NoticeResponse noticeResponse,LocalDate expiryDate){

        // LocalDate expiryDate=LocalDate.parse(noticeResponse.getExpiryDate());

        if(expiryDate.isBefore(today)){
            return false;
        }
        return true;


    }
}
