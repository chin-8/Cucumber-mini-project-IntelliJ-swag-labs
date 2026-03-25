//package utils;
//
//import com.aventstack.extentreports.ExtentReports;
//import com.aventstack.extentreports.reporter.ExtentSparkReporter;
//
//public class ExtentManager {
//    private static ExtentReports extent;
//
//    public static ExtentReports getInstance() {
//        if (extent == null) {
//            extent = new ExtentReports();
//            ExtentSparkReporter spark = new ExtentSparkReporter("reports/extent-report.html");
//            extent.attachReporter(spark);
//        }
//        return extent;
//    }
//}

package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {
    public static ExtentReports extent;
    public static ExtentReports getReport() {
        if (extent == null) {

            ExtentSparkReporter reporter =
                    new ExtentSparkReporter(
                                    "ExtentReport.html");

            reporter.config().setReportName("MiniProject Automation Report");
            reporter.config().setDocumentTitle("Test Execution Report");

            extent = new ExtentReports();
            extent.attachReporter(reporter);
        }
        return extent;
    }
}