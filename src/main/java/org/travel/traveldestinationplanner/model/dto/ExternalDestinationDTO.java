package org.travel.traveldestinationplanner.model.dto;

import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class ExternalDestinationDTO {
    private Name name;
    private List<String> capital;
    private String region;
    private String flag;
    private Long population;
    private Flags flags;
    private Map<String,CurrencyDetail> currencies;

    @Data
    public static class Name {
        private String common;
    }

    @Data
    public static class Flags {
        private String png;
        private String alt;
    }
    @Data
    public static class CurrencyDetail {
        private String name;
        private String symbol;
    }
}