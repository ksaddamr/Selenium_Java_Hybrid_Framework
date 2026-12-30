
package com.automation.utilities;

import java.io.File;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

    private static ExtentReports extent;

    public static ExtentReports getInstance() {

        if (extent == null) {
        	
        	String reportDirectory = System.getProperty("user.dir")
        	        + File.separator + "reports";

        	new File(reportDirectory).mkdirs();

        	String reportPath = reportDirectory
        	        + File.separator + "AutomationReport.html";

            ExtentSparkReporter sparkReporter =
                    new ExtentSparkReporter(reportPath);

            sparkReporter.config().setDocumentTitle(
                    "Automation Test Report");

            sparkReporter.config().setReportName(
                    "Selenium Automation Execution Report");

            extent = new ExtentReports();

            extent.attachReporter(sparkReporter);

            extent.setSystemInfo("Project", "Selenium Hybrid Framework");
            extent.setSystemInfo("Automation Tool", "Selenium");
            extent.setSystemInfo("Testing Framework", "TestNG");
            extent.setSystemInfo("Language", "Java");
        }

        return extent;
    }
}
