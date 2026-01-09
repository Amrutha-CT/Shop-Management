package com.iron.service;

import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

public interface ExcelExportService {
    /**
     * Handles the generation of the Excel workbook and writes it 
     * directly to the response output stream.
     */
    void exportToExcel(HttpServletResponse response) throws IOException;
}