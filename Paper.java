package com.example.madproject;

public class Paper {
    private int id;
    private String subject;
    private String year;
    private String paperName;
    private String filePath;
    private boolean isFinal;

    public Paper(int id, String subject, String year, String paperName, String filePath, boolean isFinal) {
        this.id = id;
        this.subject = subject;
        this.year = year;
        this.paperName = paperName;
        this.filePath = filePath;
        this.isFinal = isFinal;
    }

    // ---------- GETTERS ----------
    public int getId() { return id; }
    public String getSubject() { return subject; }
    public String getYear() { return year; }
    public String getPaperName() { return paperName; }
    public String getFilePath() { return filePath; }
    public boolean isFinal() { return isFinal; }

    // ---------- SETTERS ----------
    public void setSubject(String subject) { this.subject = subject; }
    public void setYear(String year) { this.year = year; }
    public void setPaperName(String paperName) { this.paperName = paperName; }
    public void setFilePath(String filePath) { this.filePath = filePath; }
    public void setFinal(boolean aFinal) { isFinal = aFinal; }
}
