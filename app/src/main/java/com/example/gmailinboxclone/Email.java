package com.example.gmailinboxclone;

public class Email {
    private String senderName;
    private String subject;
    private String preview;
    private String time;
    private boolean isStarred;
    private boolean isUnread;
    private int profileColor;

    // Constructor
    public Email(String senderName, String subject, String preview, String time,
                 boolean isStarred, boolean isUnread, int profileColor) {
        this.senderName = senderName;
        this.subject = subject;
        this.preview = preview;
        this.time = time;
        this.isStarred = isStarred;
        this.isUnread = isUnread;
        this.profileColor = profileColor;
    }

    // Getters
    public String getSenderName() {
        return senderName;
    }

    public String getSubject() {
        return subject;
    }

    public String getPreview() {
        return preview;
    }

    public String getTime() {
        return time;
    }

    public boolean isStarred() {
        return isStarred;
    }

    public boolean isUnread() {
        return isUnread;
    }

    public int getProfileColor() {          return profileColor;
    }

    // Setters
    public void setStarred(boolean starred) {
        isStarred = starred;
    }

    public void setUnread(boolean unread) {
        isUnread = unread;
    }
}