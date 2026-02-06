
package com.college.noticeboard.dto;

import com.college.noticeboard.enums.NoticeCategory;
import java.time.LocalDate;


public class NoticeResponse {

    private String title;
    private NoticeCategory category;
    private String postedBy;
    private LocalDate postedDate;
    private LocalDate expiryDate;

    public NoticeResponse(String title,NoticeCategory category,String postedBy,LocalDate postedDate,LocalDate expiryDate){
        this.title=title;
        this.category=category;
        this.postedBy=postedBy;
        this.postedDate=postedDate;
        this.expiryDate=expiryDate; 
    }

    public String getTitle(){
        return this.title;
    }

    public NoticeCategory  getCategory(){
        return this.category;
    }

    public LocalDate getPostedDate(){
        return this.postedDate;
    }

    public String getPostedBy(){
        return this.postedBy;
    }

    public LocalDate getExpiryDate(){
        return this.expiryDate;
    }
}
