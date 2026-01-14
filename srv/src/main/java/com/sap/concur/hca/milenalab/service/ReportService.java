package com.sap.concur.hca.milenalab.service;

import com.sap.concur.hca.milenalab.model.ReportV4;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.util.UriComponentsBuilder;
import com.sap.concur.hca.milenalab.utils.RestClientUtil;

import static com.sap.concur.hca.milenalab.utils.Constants.BASE_URI;
import static com.sap.concur.hca.milenalab.utils.Constants.REPORTS_V4;

@Service
@Slf4j
public class ReportService {

    private RestClientUtil restClientUtil;

    //constructor injection
    public ReportService(RestClientUtil restClientUtil) {
        this.restClientUtil = restClientUtil;
    }

    public ReportV4 getReport(String reportId) {
        log.info("getReport: {}", reportId);

        String reportV4URI = UriComponentsBuilder.fromHttpUrl(BASE_URI)
                .path(REPORTS_V4)
                .pathSegment(reportId)
                .build()
                .toUriString();

        log.info("reportV4URI: {}", reportV4URI);

        return restClientUtil.fetchDataAsObject(reportV4URI, ReportV4.class);
    }
}