package com.vikas.restApi.Entity;

import org.springframework.web.bind.annotation.RestController;

public class studentEntry {

    private long Id;
    private String name;
    private int marks;

    public long getId() {
        return Id;
    }

    public void setId(long id) {
        Id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getMarks() {
        return marks;
    }

    public void setMarks(int marks) {
        this.marks = marks;
    }
}
