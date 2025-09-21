package com.odibizz.apidoc.config;

import org.springframework.boot.context.properties.ConfigurationProperties;


@ConfigurationProperties(prefix = "api.doc")
public class ApiDocProperties {
private String title = "API";
private String description = "";
private String version = "0.0.1";
private String contact = "";


public String getTitle() { return title; }
public void setTitle(String title) { this.title = title; }
public String getDescription() { return description; }
public void setDescription(String description) { this.description = description; }
public String getVersion() { return version; }
public void setVersion(String version) { this.version = version; }
public String getContact() { return contact; }
public void setContact(String contact) { this.contact = contact; }
}
