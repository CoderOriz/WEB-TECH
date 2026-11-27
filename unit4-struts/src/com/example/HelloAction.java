package com.example;

import com.opensymphony.xwork2.ActionSupport;

public class HelloAction extends ActionSupport {
    private String name = "Guest";

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    @Override
    public String execute() {
        if ("redirect".equalsIgnoreCase(name)) return "goRedirect";
        return SUCCESS;
    }
}
