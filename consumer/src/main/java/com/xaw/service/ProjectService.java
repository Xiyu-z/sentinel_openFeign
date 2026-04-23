package com.xaw.service;

import com.xaw.service.impl.ProjectServiceFallback;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(value = "provider", fallback = ProjectServiceFallback.class)
public interface ProjectService {

    @GetMapping("/project/{name}")
    String findProject(@PathVariable("name") String name);
}
