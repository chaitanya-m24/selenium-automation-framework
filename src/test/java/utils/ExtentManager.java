package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import java.io.File;

public class ExtentManager {

    private static ExtentReports extent;

    public static ExtentReports getInstance() {

        if (extent == null) {

            String folderPath = System.getProperty("user.dir") + "/reports";
            String reportPath = folderPath + "/ExtentReport.html";

            File folder = new File(folderPath);
            if (!folder.exists()) {
                folder.mkdirs();
            }

            ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);

            extent = new ExtentReports();
            extent.attachReporter(spark);
        }

        return extent;
    }
}