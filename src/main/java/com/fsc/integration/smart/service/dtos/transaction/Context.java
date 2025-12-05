package com.fsc.integration.smart.service.dtos.transaction;

public class Context {

    private int reportYear;
    private int reportMonth;

    public Context() {
    }

    public int getReportYear() {
        return reportYear;
    }

    public void setReportYear(int reportYear) {
        this.reportYear = reportYear;
    }

    public int getReportMonth() {
        return reportMonth;
    }

    public void setReportMonth(int reportMonth) {
        this.reportMonth = reportMonth;
    }
}
