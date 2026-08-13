package com.codesnippetmanager;

import java.io.Serializable;
import java.time.LocalDateTime;

public class Snippet implements Serializable {

    private static final long serialVersionUID = 1L;

    private int id;
    private String title;
    private String language;
    private String code;
    private String tags;
    private LocalDateTime createdDate;

    public Snippet() {
    }

    public Snippet(int id, String title, String language,
                   String code, String tags) {

        this.id = id;
        this.title = title;
        this.language = language;
        this.code = code;
        this.tags = tags;
        this.createdDate = LocalDateTime.now();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTags() {
        return tags;
    }

    public void setTags(String tags) {
        this.tags = tags;
    }

    public LocalDateTime getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDateTime createdDate) {
        this.createdDate = createdDate;
    }

    @Override
    public String toString() {

        return "\n------------------------------" +
               "\nID : " + id +
               "\nTitle : " + title +
               "\nLanguage : " + language +
               "\nTags : " + tags +
               "\nCreated : " + createdDate +
               "\nCode :\n" + code +
               "\n------------------------------";
    }
}