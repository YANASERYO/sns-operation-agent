package com.yanase.snsagent.dto;

public class SnsPostRequest {
	private String songTitle;
	private String videoContent;
	private String purpose;
	private String mood;
	private String featuredMember;
	private String platform;
	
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

}
