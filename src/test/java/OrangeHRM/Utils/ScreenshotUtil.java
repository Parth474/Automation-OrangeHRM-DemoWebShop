package OrangeHRM.Utils;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtil {

	public static synchronized String takeScreenshot(WebDriver driver, String testName) {
		try {
			File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			String ts = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss_SSS").format(new Date());
			String fileName = testName + "_" + ts + ".png";
			Path targetDir = Path.of(System.getProperty("user.dir"), "screenshots");
			if (!Files.exists(targetDir)) {
				Files.createDirectories(targetDir);
			}
			Path target = targetDir.resolve(fileName);
			Files.copy(src.toPath(), target, StandardCopyOption.REPLACE_EXISTING);
			return target.toString();
		} catch (Exception e) {
			System.err.println("Unable to capture screenshot: " + e.getMessage());
			return null;
		}
	}
}
