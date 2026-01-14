package com.sap.concur.hca.milenalab.controller;

import com.sap.concur.hca.milenalab.model.ReportV4;
import com.sap.concur.hca.milenalab.service.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class ReportController {

    private final ReportService reportService;

    @GetMapping("/test/report/{reportId}")
    public ReportV4 test(@PathVariable String reportId) {
        return reportService.getReport(reportId);
    }
}