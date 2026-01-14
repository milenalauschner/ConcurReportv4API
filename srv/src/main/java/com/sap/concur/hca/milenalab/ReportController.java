//package com.sap.concur.hca.milenalab;
//
//import com.sap.concur.hca.milenalab.service.ReportService;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RequestParam;
//import org.springframework.web.bind.annotation.RestController;
//
//import java.util.List;
//
//@RestController
//@Slf4j
//
//public class ReportController {
//    private final ReportService reportService;
//    public ReportService (ReportService reportService) {
//        this.reportService = reportService;
//    }
//
//    @GetMapping("/imageUrls")
//    public ResponseEntity<List<String>> getImageURLs(@RequestParam(name = "reportId") List<String> reportIds) {
//
//        log.debug("Endpoint '/imageUrls' accessed with reportIds: {}", String.join(", ", reportIds));
//        List<String> reports = reportService.getSignedImageUrls(reportIds);
//        return ResponseEntity.ok(reports);
//    }
//
//
//}
