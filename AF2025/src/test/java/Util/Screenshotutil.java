package Util;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.apache.commons.io.FileUtils;

public class Screenshotutil {

    public static String takeScreenshot(WebDriver driver, String testName) {
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String filePath = "src/test/resources/Screenshots/" + testName + "_" + timestamp + ".png";
        File deleting=new File("src/test/resources/Screenshots/");
        TakesScreenshot ts = (TakesScreenshot) driver;
        File src = ts.getScreenshotAs(OutputType.FILE);
        File dest = new File(filePath);

        try {
        	 File[] toDeleteFiles=deleting.listFiles();
             for(File s:toDeleteFiles) {
            	System.out.println("deleting screenshot : "+s.getName());
             	s.delete();
             }
            FileUtils.copyFile(src, dest);
            System.out.println("Screenshot taken: " + filePath);
        } catch (IOException e) {
            System.out.println("Failed to take screenshot: " + e.getMessage());
        }

        return filePath;
    }
}
