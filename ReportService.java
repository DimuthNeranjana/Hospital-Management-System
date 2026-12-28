package com.smartcare.smartcare.service;

/**
 * ReportService interface from the updated UML. One implementation per
 * report type (e.g. BillingReport, AdmissionReport) returns the report
 * contents as a String (HTML/PDF path/text payload).
 */
public interface ReportService {
    String generateReport(String type);
}
