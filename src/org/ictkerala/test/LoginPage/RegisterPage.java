package org.ictkerala.test.LoginPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;



public class RegisterPage {
	WebDriver driver;
	
	public RegisterPage(WebDriver driver) {
		this.driver=driver;
	}
	
	public void setUser(String un) {
		WebElement user=driver.findElement(By.cssSelector("input[name^='name']"));
		user.clear();
		user.sendKeys(un);
	}
	public void setDob(String day, String mnth, String yr) {
		Select days=new Select(driver.findElement(By.xpath("//select[starts-with(@name,'DOB_Day')]")));
		days.selectByVisibleText(day);
		Select month=new Select(driver.findElement(By.xpath("//select[starts-with(@name,'DOB_Month')]")));
		month.selectByVisibleText(mnth);
		Select year=new Select(driver.findElement(By.xpath("//select[starts-with(@name,'DOB_Year')]")));
		year.selectByVisibleText(yr);
	}
		

	public void setFemale() {
		WebElement female=driver.findElement(By.xpath("//input[starts-with(@value,'f')]"));
		female.click();
	}
	public void setMale() {
		WebElement male=driver.findElement(By.xpath("//input[starts-with(@value,'m')]"));
		male.click();
	}
	public void setCon(String con) {
		Select country=new Select(driver.findElement(By.xpath("//select[starts-with(@name,'country')]")));
		country.selectByVisibleText(con);
	}
	public void setCity(String cty) {
		Select city=new Select(driver.findElement(By.xpath("//select[starts-with(@name,'city')]")));
		city.selectByVisibleText(cty);
	}
	public void setRediffMail(String mail) {
		WebElement rediffmail=driver.findElement(By.xpath("//input[starts-with(@name,'login')]"));
		rediffmail.clear();
		rediffmail.sendKeys(mail);
	}
	public void setChkmail() {
		WebElement chkmail=driver.findElement(By.xpath("//input[starts-with(@name,'btnchkavail')]"));
		chkmail.click();
	}
	public void setPass(String pass) {
		WebElement passw=driver.findElement(By.xpath("//input[starts-with(@name,'pass')]"));
		passw.clear();
		passw.sendKeys(pass);
	}
	public void setRecov(String rpass) {
		WebElement repass=driver.findElement(By.xpath("//input[starts-with(@name,'confirm_passw')]"));
		repass.clear();
		repass.sendKeys(rpass);
	}
	public void setaltEmail(String email) {
		WebElement altemail=driver.findElement(By.xpath("//input[starts-with(@name,'altemail')]"));
		altemail.clear();
		altemail.sendKeys(email);
	}
	public void setMobilenum(String num) {
		WebElement mobnum=driver.findElement(By.id("mobno"));
		mobnum.clear();
		mobnum.sendKeys(num);
	}
//	public void setClick() {
//		WebElement aclick=driver.findElement(By.xpath("//input[starts-with(@name,'chk_altemail')]"));
//		aclick.click();
//	}
//	public void setSq(String selectqv) {
//		Select qv=new Select(driver.findElement(By.xpath("//select[starts-with(@name,'hint')]")));
//		qv.selectByVisibleText(selectqv);
//	}
//	public void setAns(String ans) {
//		WebElement answ=driver.findElement(By.xpath("//input[starts-with(@name,'hint')]"));
//		answ.clear();
//		answ.sendKeys(ans);
//	}
//	public void setMother(String mom) {
//		WebElement mother=driver.findElement(By.xpath("//input[starts-with(@name,'mothername')]"));
//		mother.clear();
//		mother.sendKeys(mom);
//	}
	public void setCrte() {
		WebElement acreate=driver.findElement(By.xpath("//input[@type='submit']"));
		acreate.click();
	}
}

//Select newobj=new Select(driver.findElement(By.xpath("//select[starts-with(@name,'DOB_Day')]")));
//newobj.selectByVisibleText("11");
//Select mnth=new Select(driver.findElement(By.xpath("//select[starts-with(@name,'DOB_Month')]")));
//mnth.selectByVisibleText("OCT");
//Select yr=new Select(driver.findElement(By.xpath("//select[starts-with(@name,'DOB_Year')]")));
//yr.selectByVisibleText("2001");
//Select cty=new Select(driver.findElement(By.xpath("//select[starts-with(@name,'city')]")));
//cty.selectByVisibleText("Bangalore");
//WebElement rediffmail=driver.findElement(By.xpath("//input[starts-with(@id,'login')]"));
//rediffmail.sendKeys("akash1234");
