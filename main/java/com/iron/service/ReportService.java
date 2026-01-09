package com.iron.service;

import java.util.Map;

public interface ReportService {
    Map<String, Object> getReportData(String range, String startDate, String endDate);
}