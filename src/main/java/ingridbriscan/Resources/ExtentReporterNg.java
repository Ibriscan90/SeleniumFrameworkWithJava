package ingridbriscan.Resources;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReporterNg {
	
	
	public static ExtentReports getReportObject()
	{
		//ExtentReports, ExtentSparkReporter 
		
		//extentsparkreporter helper class creates the basic configuration of the report
		//this reports to ExtentReports class
		String path = System.getProperty("user.dir")+"\\reports\\index.html";
		ExtentSparkReporter reporter = new ExtentSparkReporter(path);
		reporter.config().setReportName("Extent Reports Web Automation Results");
		//set report title
		reporter.config().setDocumentTitle("Extent Reports Test results");
		ExtentReports extent = new ExtentReports();
		//main class that drives the reporting execution, consolidates test executions
		extent.attachReporter(reporter);
		//sets tester information
		extent.setSystemInfo("Tester", "Ingrid Briscan");
		extent.createTest(path);
		
		return extent;
	}

}
