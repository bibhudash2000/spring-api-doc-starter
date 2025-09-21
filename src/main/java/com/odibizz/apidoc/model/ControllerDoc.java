package com.odibizz.apidoc.model;

import java.util.*;

public class ControllerDoc {
private String name;
private List<EndpointDoc> endpoints = new ArrayList<>();

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<EndpointDoc> getEndpoints() {
        return endpoints;
    }

    public void setEndpoints(List<EndpointDoc> endpoints) {
        this.endpoints = endpoints;
    }
}
