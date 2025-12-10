package Academy.resuorces;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportNG {

	
	public static ExtentReports getReportObject() {
		// ExtantReports , ExtentSparkReport
		String path = System.getProperty("user.dir")+"\\reports\\index.html";
		ExtentSparkReporter reports = new ExtentSparkReporter(path);
		reports.config().setReportName("Web Automation Results"); // change name 
		reports.config().setDocumentTitle("Test Result"); // change title name 
		
		ExtentReports extent=new ExtentReports();
		extent.attachReporter(reports);
		extent.setSystemInfo("Tester", "Chary");
		return extent;
	}

	

}
