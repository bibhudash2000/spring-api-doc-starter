package com.odibizz.apidoc.model;

import java.util.ArrayList;
import java.util.List;

public class ApiDocumentation {
    private String title;
    private String description;
    private String version;
    private String contact;
    private List<ControllerDoc> controllers = new ArrayList<>();

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public List<ControllerDoc> getControllers() {
        return controllers;
    }

    public void setControllers(List<ControllerDoc> controllers) {
        this.controllers = controllers;
    }
}
