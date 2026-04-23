package com.xaw.service.impl;


import com.xaw.service.ProjectService;
import org.springframework.stereotype.Component;

@Component
public class ProjectServiceFallback implements ProjectService {
    @Override
    public String findProject(String name) {
        return "服务调用失败，已熔断！provider 服务不可用";
    }
}
