package com.odibizz.apidoc.model;

import java.util.ArrayList;
import java.util.List;

public class EndpointDoc {
    private String httpMethod;
    private List<String> paths;
    private List<ParameterDoc> parameters = new ArrayList<>();
    private String returnType;
    private String description;

    public String getHttpMethod() {
        return httpMethod;
    }

    public void setHttpMethod(String httpMethod) {
        this.httpMethod = httpMethod;
    }

    public List<String> getPaths() {
        return paths;
    }

    public void setPaths(List<String> paths) {
        this.paths = paths;
    }

    public List<ParameterDoc> getParameters() {
        return parameters;
    }

    public void setParameters(List<ParameterDoc> parameters) {
        this.parameters = parameters;
    }

    public String getReturnType() {
        return returnType;
    }

    public void setReturnType(String returnType) {
        this.returnType = returnType;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
