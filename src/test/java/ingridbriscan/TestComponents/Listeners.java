package ingridbriscan.TestComponents;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import ingridbriscan.Resources.ExtentReporterNg;

public class Listeners extends BaseTest implements ITestListener{
	
			ExtentTest test;
			ExtentReports extent = ExtentReporterNg.getReportObject();
			//object is thread safe - concurrency doesnt affect the execution and reporting 
			ThreadLocal<ExtentTest> extentTest = new ThreadLocal<ExtentTest>(); //Thread safe
			@Override
			public void onTestStart(ITestResult result) {
				// TODO Auto-generated method stub
				test = extent.createTest(result.getMethod().getMethodName());
				extentTest.set(test);//unique thread id(ErrorValidationTest)->test
			}

			@Override
			public void onTestSuccess(ITestResult result) {
				// TODO Auto-generated method stub
				extentTest.get().log(Status.PASS, "Test Passed");
				
			}

			@Override
			public void onTestFailure(ITestResult result) {
				//gets the thread id of the test via extentTest
				extentTest.get().fail(result.getThrowable());//
				
				//gets driver information
				try {
					driver = (WebDriver) result.getTestClass().getRealClass().getField("driver")
							.get(result.getInstance());
				//gets a generic exception and prints it	
				} catch (Exception e1) {
					e1.printStackTrace();
				}
				
				
				
				String filePath = null;
				try {
					
					filePath = getScreenshot(result.getMethod().getMethodName(),driver);
				} catch (IOException e) {
					e.printStackTrace();
				}
				extentTest.get().addScreenCaptureFromPath(filePath, result.getMethod().getMethodName());
				
				
				//Screenshot, Attach to report
							
			}

			@Override
			public void onTestSkipped(ITestResult result) {
				// TODO Auto-generated method stub
				
			}

			@Override
			public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
				// TODO Auto-generated method stub
				
			}

			@Override
			public void onStart(ITestContext context) {
				// TODO Auto-generated method stub
				
			}

			@Override
			public void onFinish(ITestContext context) {
				// flush after all test cases that ran
				//makes sure that reports are generated
				extent.flush();
				
			}
			
			
			
			

		}
