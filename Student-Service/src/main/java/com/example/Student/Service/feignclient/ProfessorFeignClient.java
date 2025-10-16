package com.example.Student.Service.feignclient;

import com.example.Student.Service.dto.ProfessorDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(name = "professor-service", url = "http://localhost:8082")
public interface ProfessorFeignClient {

    @GetMapping("/api/professors")
    List<ProfessorDTO> getAll(@RequestParam("token") String token);

    @GetMapping("/api/professors/{id}")
    ProfessorDTO getById(@PathVariable("id") Long id, @RequestParam("token") String token);
}
