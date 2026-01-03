package com.yourcompany.diarymanager.model;

import java.io.Serializable;
import java.time.LocalDateTime;

public class DiaryEntry implements Serializable {

    private String title;
    private String content;
    private LocalDateTime timestamp;

    public DiaryEntry(String title, String content, LocalDateTime timestamp) {
        this.title = title;
        this.content = content;
        this.timestamp = timestamp;
    }

    public String getTitle() { return title; }
    public String getContent() { return content; }
    public LocalDateTime getTimestamp() { return timestamp; }

    @Override
    public String toString() {
        return title + " (" + timestamp.toLocalDate() + ")";
    }
}
