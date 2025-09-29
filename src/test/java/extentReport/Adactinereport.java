package extentReport;

import org.testng.ITestContext;
import org.testng.ITestResult;
import org.testng.ITestListener;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class Adactinereport implements ITestListener {
	
	public ExtentSparkReporter report;
	public ExtentReports extent;
	public ExtentTest test;
	public void onStart(ITestContext tr) {
		
		report = new ExtentSparkReporter("C:\\Users\\Admin\\eclipse-workspace\\EMS-Project\\reports\\Ada_all_functionality.html");
		report.config().setReportName("Adactin-Hotel");
		report.config().setDocumentTitle("Adactin_whole Functionality");
		report.config().setTheme(Theme.STANDARD);
		
		extent = new ExtentReports();
		extent.attachReporter(report);
		extent.setSystemInfo("UserName", "VaraLaxmi");
		extent.setSystemInfo("OS", "Windows");
		extent.setSystemInfo("Browser", "Chrome");
		extent.setSystemInfo("Environment", "QA Environment");
		extent.setSystemInfo("HostName", "Local Host");
		
	}
	
	public void onTestSuccess(ITestResult tr) {
		test = extent.createTest(tr.getName());
		test.log(Status.PASS, MarkupHelper.createLabel(tr.getName(), ExtentColor.GREEN));
	}
	
	public void onTestFailure(ITestResult tr) {
		test = extent.createTest(tr.getName());
		test.log(Status.FAIL, MarkupHelper.createLabel(tr.getName(), ExtentColor.RED));
	}
	
	public void onTestSkipped(ITestResult tr) {
		test = extent.createTest(tr.getName());
		test.log(Status.SKIP, MarkupHelper.createLabel(tr.getName(), ExtentColor.YELLOW));
	}

	public void onFinish(ITestContext context) {	
		extent.flush();				//It will remove the un-neccessary data
	}
	


}

	


