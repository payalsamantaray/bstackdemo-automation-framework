package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportManager {


    //One report instance for whole project
    public static ExtentReports extent;

    //Then we create method
    public static ExtentReports getReport() {


        if (extent == null) {


          ExtentSparkReporter spark = new ExtentSparkReporter("target/ExtentReport.html");
            spark.config().setTheme(Theme.DARK);

            extent = new ExtentReports();
            extent.attachReporter(spark);
        }

        return extent;
    }
}
