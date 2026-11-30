package com.alexander.services.gateway.config;

import lombok.RequiredArgsConstructor;
import org.springframework.http.server.PathContainer;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.util.pattern.PathPatternParser;

@Component
@RequiredArgsConstructor
public class RouterValidator {

    private final GatewaySecurityProperties properties;

    public boolean isSecured(ServerHttpRequest request) {
        PathPatternParser pathPatternParser = new PathPatternParser();
        String path = request.getPath().pathWithinApplication().value();
        return properties.getOpenApiEndpoints().stream().map(pathPatternParser::parse).noneMatch(pattern -> pattern.matches(PathContainer.parsePath(path)));
    }

}
