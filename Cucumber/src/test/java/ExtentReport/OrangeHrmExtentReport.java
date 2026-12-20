package ExtentReport;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentReporter;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class OrangeHrmExtentReport {

	public static ExtentSparkReporter reporter;
	
	public static ExtentReports extent;
	
	
	public static ExtentReports getReportInstance() {
		
		if (extent == null) {
			
			reporter = new ExtentSparkReporter("Reports/OrangeHRMReport.html");
			reporter.config().setReportName("OrangeHRM Login Test");
			reporter.config().setDocumentTitle("Automation Report");
			reporter.config().setTheme(Theme.DARK);
			
			
			
			extent = new ExtentReports();
			extent.attachReporter(reporter);
			extent.setSystemInfo("Domain", "orangehrmlive.com");
			extent.setSystemInfo("Browser Name", "Chrome");
			extent.setSystemInfo("Host", "depolyed");
			extent.setSystemInfo("Tester Name", "Aniket");
			
		}
		
		return extent;
		
	}
	
	
	
	
	
}
