package com.baybaka.api.controller;

import com.baybaka.api.model.Report;
import com.baybaka.api.reporitory.RandomDataRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class ReportController {

    private final RandomDataRepository randomDataRepository;

    @GetMapping("/reports")
    public List<Report> getReports(@RequestParam(defaultValue = "5") int count) {
        return randomDataRepository.generateRandomReports(count);
    }
}
