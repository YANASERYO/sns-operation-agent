package com.yanase.snsagent.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class SnsPost {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String songTitle;

    @Column(length = 2000)
    private String videoContent;

    @Column(length = 2000)
    private String purpose;

    private String mood;

    private String featuredMember;

    private String platform;

    @Column(length = 2000)
    private String generatedCaption;

    @Column(length = 1000)
    private String generatedTitle;

    @Column(length = 1000)
    private String generatedFixedComment;

    @Column(length = 1000)
    private String generatedHashtags;

    @Column(length = 2000)
    private String generatedStoryIdea;

    private LocalDateTime createdAt = LocalDateTime.now();

    public Long getId() {
        return id;
    }

    public String getSongTitle() {
        return songTitle;
    }

    public void setSongTitle(String songTitle) {
        this.songTitle = songTitle;
    }

    public String getVideoContent() {
        return videoContent;
    }

    public void setVideoContent(String videoContent) {
        this.videoContent = videoContent;
    }

    public String getPurpose() {
        return purpose;
    }

    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }

    public String getMood() {
        return mood;
    }

    public void setMood(String mood) {
        this.mood = mood;
    }

    public String getFeaturedMember() {
        return featuredMember;
    }

    public void setFeaturedMember(String featuredMember) {
        this.featuredMember = featuredMember;
    }

    public String getPlatform() {
        return platform;
    }

    public void setPlatform(String platform) {
        this.platform = platform;
    }

    public String getGeneratedCaption() {
        return generatedCaption;
    }

    public void setGeneratedCaption(String generatedCaption) {
        this.generatedCaption = generatedCaption;
    }

    public String getGeneratedTitle() {
        return generatedTitle;
    }

    public void setGeneratedTitle(String generatedTitle) {
        this.generatedTitle = generatedTitle;
    }

    public String getGeneratedFixedComment() {
        return generatedFixedComment;
    }

    public void setGeneratedFixedComment(String generatedFixedComment) {
        this.generatedFixedComment = generatedFixedComment;
    }

    public String getGeneratedHashtags() {
        return generatedHashtags;
    }

    public void setGeneratedHashtags(String generatedHashtags) {
        this.generatedHashtags = generatedHashtags;
    }

    public String getGeneratedStoryIdea() {
        return generatedStoryIdea;
    }

    public void setGeneratedStoryIdea(String generatedStoryIdea) {
        this.generatedStoryIdea = generatedStoryIdea;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}