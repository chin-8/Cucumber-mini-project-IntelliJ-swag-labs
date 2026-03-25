//package utils;
//
//import org.apache.commons.io.FileUtils;
//import org.openqa.selenium.*;
//import java.io.File;
//import java.io.IOException;
//import org.openqa.selenium.OutputType;
//import org.openqa.selenium.TakesScreenshot;
//import org.openqa.selenium.WebDriver;
//
//import org.openqa.selenium.io.FileHandler;
//
//public class Screenshot {
//
//    public static String takeScreenshot(WebDriver driver, String name) {
//        String folderPath = System.getProperty("user.dir") + "/reports/screenshots/";
//        new File(folderPath).mkdirs();
//
//        String filePath = folderPath + name + ".png";
//
//        try {
//            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
//            FileUtils.copyFile(src, new File(filePath));
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
//
//        // IMPORTANT: return relative path
//        return "screenshots/" + name + ".png";
//    }
//}

package utils;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class Screenshot {
    public static String capture(WebDriver driver, String status, String testname) {
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String path = System.getProperty("user.dir")
                + "/test-output/screenshots/" + status + "/";

        File folder = new File(path);
        folder.mkdirs();
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        String filePath = path + testname + "_" + timestamp + ".png";

        try {
            FileUtils.copyFile(src, new File(filePath));
            System.out.println("[SCREENSHOT SAVED] " + new File(filePath).getAbsolutePath());
        } catch (Exception e) {
            System.out.println("[SCREENSHOT ERROR] " + e.getMessage());
        }
        return filePath;

    }
}



