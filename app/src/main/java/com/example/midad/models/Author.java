package com.example.midad.models;

public class Author {
    private String authorId;
    private String authorName;
    private int workCount;
    private String topSubject;

    public Author() {}

    public Author(String authorId, String name, int workCount, String topSubject) {
        this.authorId = authorId;
        this.authorName = name;
        this.workCount = workCount;
        this.topSubject = topSubject;
    }

    public String getAuthorId() {return authorId;}
    public void setAuthorId(String authorId) {this.authorId = authorId;}
    public String getAuthorName() {return authorName;}
    public void setAuthorName(String authorName) {this.authorName = authorName;}
    public int getWorkCount() {return workCount;}
    public void setWorkCount(int workCount) {this.workCount = workCount;}
    public String getTopSubject() {return topSubject;}
    public void setTopSubject(String topSubject) {this.topSubject = topSubject;}
}
