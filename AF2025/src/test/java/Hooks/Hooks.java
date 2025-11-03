package Hooks;

import java.io.File;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;

import Util.Config;
import Util.DriverFactory;
import Util.Logutil;
import Util.Screenshotutil;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.Status;

public class Hooks {
	WebDriver driver;
	private static Logger logger;
    @Before
    public void setUp(Scenario scenario) {
        // You can read browser from config file or system property
       driver= DriverFactory.initDriver(Config.prop("Browser"));
      
       File logFile=new File("C:\\Users\\Suraj G\\eclipse2\\AF2025\\logs\\app.log");
       logFile.delete();
       logger=Logutil.getLogger(Hooks.class);
       logger.info("Test Scenario started "+ scenario.getName());
       
    }

    @After
    public void tearDown(Scenario scenario) {
    	Status status=scenario.getStatus();
    	if(status.toString()=="FAILED") {
    	Screenshotutil.takeScreenshot(driver, scenario.getName());
    	
    	logger.error(scenario.getStatus());}
    	else {
    		logger.info(scenario.getName()+" got  was Passed");
    		}
        DriverFactory.quitDriver();
        
    }
}
