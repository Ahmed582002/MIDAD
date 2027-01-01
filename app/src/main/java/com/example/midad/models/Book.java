package com.example.midad.models;

public class Book {
    private String workId;
    private String title;
    private String authorId;
    private String authorName;
    private int coverId;
    private double rating;
    private int pages;
    private int firstYear;

    public Book() {}
    public Book(String workId, String title, String authorId, String authorName,
                int coverId, double rating, int pages, int firstYear) {
        this.workId = workId;
        this.title = title;
        this.authorId = authorId;
        this.authorName = authorName;
        this.coverId = coverId;
        this.rating = rating;
        this.pages = pages;
        this.firstYear = firstYear;
    }

    public String getWorkId() {return workId;}
    public void setWorkId(String workId) {this.workId = workId;}
    public String getTitle() {return title;}
    public void setTitle(String title) {this.title = title;}
    public String getAuthorId() {return authorId;}
    public void setAuthorId(String authorId) {this.authorId = authorId;}
    public String getAuthorName() {return authorName;}
    public void setAuthorName(String authorName) {this.authorName = authorName;}
    public int getCoverId() {return coverId;}
    public void setCoverId(int coverId) {this.coverId = coverId;}
    public double getRating() {return rating;}
    public void setRating(double rating) {this.rating = rating;}
    public int getPages() {return pages;}
    public void setPages(int pages) {this.pages = pages;}
    public int getFirstYear() {return firstYear;}
    public void setFirstYear(int firstYear) {this.firstYear = firstYear;}

}
