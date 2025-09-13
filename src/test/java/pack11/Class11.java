package pack11;

import org.openqa.selenium.chrome.ChromeDriver;

public class Class11 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		
		ChromeDriver driver=new ChromeDriver();

		driver.get("https://www.google.co.in/");
		
		Thread.sleep(3000);
		
		driver.close();
		
	}

}
