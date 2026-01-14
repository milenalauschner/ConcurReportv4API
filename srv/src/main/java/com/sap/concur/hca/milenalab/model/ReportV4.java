package com.sap.concur.hca.milenalab.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)

// Deserializing Reports v4 payload
public class ReportV4 {

    private String reportId;
    private String name;

    private Amount reportTotal;

    private List<Link> links;

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Amount {
        private BigDecimal value;
        private String currencyCode;
    }

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Link {
        private String rel;
        private String href;
        private String method;
    }
}
