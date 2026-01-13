package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

    public static ExtentReports getReport() {
        ExtentSparkReporter reporter =
                new ExtentSparkReporter("target/ExtentReport.html");

        reporter.config().setReportName("Risk Driven QA Automation Report");
        reporter.config().setDocumentTitle("Automation Results");

        ExtentReports extent = new ExtentReports();
        extent.attachReporter(reporter);

        return extent;
    }
}
