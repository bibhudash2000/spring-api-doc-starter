package com.odibizz.apidoc.service;


import com.odibizz.apidoc.annotation.ApiDoc;
import com.odibizz.apidoc.annotation.ApiDocIgnore;
import com.odibizz.apidoc.config.ApiDocProperties;
import com.odibizz.apidoc.model.ApiDocumentation;
import com.odibizz.apidoc.model.ControllerDoc;
import com.odibizz.apidoc.model.EndpointDoc;
import com.odibizz.apidoc.model.ParameterDoc;
import org.springframework.core.DefaultParameterNameDiscoverer;
import org.springframework.core.ParameterNameDiscoverer;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.mvc.method.RequestMappingInfo;
import org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerMapping;

import java.lang.reflect.Parameter;
import java.util.*;

public class ApiDocService {
    private final RequestMappingHandlerMapping mapping;
    private final ApiDocProperties props;
    private final ParameterNameDiscoverer nameDiscoverer = new DefaultParameterNameDiscoverer();

    public ApiDocService(RequestMappingHandlerMapping mapping, ApiDocProperties props) {
        this.mapping = mapping;
        this.props = props;
    }

    public ApiDocumentation collect() {
        ApiDocumentation doc = new ApiDocumentation();
        doc.setTitle(props.getTitle());
        doc.setDescription(props.getDescription());
        doc.setVersion(props.getVersion());
        doc.setContact(props.getContact());

        Map<String, ControllerDoc> controllers = new TreeMap<>();

        Map<RequestMappingInfo, HandlerMethod> handlerMethods = mapping.getHandlerMethods();
        for (Map.Entry<RequestMappingInfo, HandlerMethod> e : handlerMethods.entrySet()) {
            HandlerMethod hm = e.getValue();
            Class<?> controllerType = hm.getBeanType();

            // skip if annotated with @ApiDocIgnore
            if (controllerType.isAnnotationPresent(ApiDocIgnore.class) || hm.getMethod().isAnnotationPresent(ApiDocIgnore.class)) {
                continue;
            }

            String controllerName = controllerType.getSimpleName();
            ControllerDoc controllerDoc = controllers.computeIfAbsent(controllerName, k -> new ControllerDoc());
            controllerDoc.setName(controllerName);

            EndpointDoc endpoint = new EndpointDoc();
            RequestMappingInfo info = e.getKey();
            List<String> paths = new ArrayList<>();
            if (info.getPathPatternsCondition() != null) {
                info.getPathPatternsCondition().getPatterns()
                        .forEach(p -> paths.add(p.getPatternString()));
            }
            // Fallback to old Ant-based PatternsCondition (for compatibility)
            else if (info.getPatternsCondition() != null) {
                paths.addAll(info.getPatternsCondition().getPatterns());
            }
            endpoint.setPaths(paths);

            // HTTP methods
            Set<RequestMethod> methods = new HashSet<>();
            info.getMethodsCondition().getMethods().forEach(m -> endpoint.setHttpMethod(m.name()));

            // If no explicit methods, set as ALL (or try to infer)
            if (endpoint.getHttpMethod() == null) endpoint.setHttpMethod("GET/POST/PUT/DELETE");

            // parameters
            List<ParameterDoc> params = new ArrayList<>();
            java.lang.reflect.Parameter[] methodParams = hm.getMethod().getParameters();
            for (Parameter p : methodParams) {
                ParameterDoc pd = new ParameterDoc();
                pd.setType(p.getType().getSimpleName());
                pd.setRequired(false);
                pd.setName(p.getName());


                if (p.isAnnotationPresent(org.springframework.web.bind.annotation.PathVariable.class)) {
                    pd.setIn("path");
                    org.springframework.web.bind.annotation.PathVariable pv = p.getAnnotation(org.springframework.web.bind.annotation.PathVariable.class);
                    if (!pv.name().isEmpty()) pd.setName(pv.name());
                    pd.setRequired(pv.required());
                } else if (p.isAnnotationPresent(org.springframework.web.bind.annotation.RequestParam.class)) {
                    pd.setIn("query");
                    org.springframework.web.bind.annotation.RequestParam rp = p.getAnnotation(org.springframework.web.bind.annotation.RequestParam.class);
                    if (!rp.name().isEmpty()) pd.setName(rp.name());
                    pd.setRequired(rp.required());
                } else if (p.isAnnotationPresent(org.springframework.web.bind.annotation.RequestBody.class)) {
                    pd.setIn("body");
                    org.springframework.web.bind.annotation.RequestBody rb = p.getAnnotation(org.springframework.web.bind.annotation.RequestBody.class);
                    pd.setRequired(rb.required());
                } else {
                    // fallback: treat as query/body depending on type (simple heuristic)
                    pd.setIn("query");
                }
                params.add(pd);
            }
            endpoint.setParameters(params);


            // return type
            endpoint.setReturnType(hm.getMethod().getReturnType().getSimpleName());


            // description from @ApiDoc if present
            if (hm.getMethod().isAnnotationPresent(ApiDoc.class)) {
                endpoint.setDescription(hm.getMethod().getAnnotation(ApiDoc.class).description());
            } else if (controllerType.isAnnotationPresent(ApiDoc.class)) {
                endpoint.setDescription(controllerType.getAnnotation(ApiDoc.class).description());
            }


            controllerDoc.getEndpoints().add(endpoint);
        }


        doc.setControllers(new ArrayList<>(controllers.values()));
        return doc;
    }
}
