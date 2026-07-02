package net.engineeringdigest.journalApp.entity;

public class JournalEntry {
    private Long Id;
    private String Title;
    private String Content;

    public long getId() {
        return Id;
    }
    public void setId(long id) {
        Id = id;
    }
    public String getTitle() {
        return Title;
    }
    public void setTitle(String title) {
        Title = title;
    }
    public String getContent() {
        return Content;
    }
    public void setContent(String content) {
        Content = content;
    }


}
