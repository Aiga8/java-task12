package ru.netology.domain;

public class Post {

    private int id;
    private int authorId;
    private String avatarUrl;
    private boolean isVerified;
    private String authorProfileUrl;
    private String text;
    private String imageUrl;
    private int reactionCount;
    private int sharingCount;
    private String postDate;

    
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public int getAuthorId() {
        return authorId;
    }
    public void setAuthorId(int authorId) {
        this.authorId = authorId;
    }
    public String getAvatarUrl() {
        return avatarUrl;
    }
    public void setAvatarUrl(String avatarUrl) {
        this.avatarUrl = avatarUrl;
    }
    public boolean isVerified() {
        return isVerified;
    }
    public void setVerified(boolean isVerified) {
        this.isVerified = isVerified;
    }
    public String getAuthorProfileUrl() {
        return authorProfileUrl;
    }
    public void setAuthorProfileUrl(String authorProfileUrl) {
        this.authorProfileUrl = authorProfileUrl;
    }
    public String getText() {
        return text;
    }
    public void setText(String text) {
        this.text = text;
    }
    public String getImageUrl() {
        return imageUrl;
    }
    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }
    public int getReactionCount() {
        return reactionCount;
    }
    public void setReactionCount(int reactionCount) {
        this.reactionCount = reactionCount;
    }
    public int getSharingCount() {
        return sharingCount;
    }
    public void setSharingCount(int sharingCount) {
        this.sharingCount = sharingCount;
    }
    public String getPostDate() {
        return postDate;
    }
    public void setPostDate(String postDate) {
        this.postDate = postDate;
    }
    

    
}
