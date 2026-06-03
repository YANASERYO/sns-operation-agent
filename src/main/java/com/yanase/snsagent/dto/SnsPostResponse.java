package com.yanase.snsagent.dto;

public class SnsPostResponse {
	private String caption;
	private String title;
	private String fixedComment;
	private String hashtags;
	private String storyIdea;
	
	public String getCaption() {
		return caption;
	}
	
	public void setCaption(String caption) {
		this.caption = caption;
	}
	
	public String getTitle() {
		return title;
	}
	
	public void setTitle(String title) {
		this.title = title;
	}
	
	public String getFixedComment() {
		return fixedComment;
	}
	
	public void setFixedComment(String fixedComment) {
		this.fixedComment = fixedComment;
	}
	
	public String getHashtags() {
		return hashtags;
	}
	
	public void setHashtags(String hashtags) {
		this.hashtags = hashtags;
	}
	
	public String getStoryIdea() {
		return storyIdea;
	}
	
	public void setStoryIdea(String storyIdea) {
		this.storyIdea = storyIdea;
	}

}
