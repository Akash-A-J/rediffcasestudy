package org.ictkerala.test.testcases;

import org.ictkerala.test.LoginPage.RegisterPage;

public class RegisterTest extends Configration{
	RegisterPage obj;
	public RegisterTest() {
		setUp();
		obj=new RegisterPage(driver);
	}
	public void tc_001() {
		obj.setUser("Akash A J");
		obj.setDob("18", "OCT", "2001");
		obj.setFemale();
		obj.setMale();
		obj.setCon("India");
		obj.setCity("Bangalore");
		obj.setRediffMail("akashaj1232gmail.com");
		obj.setChkmail();
		obj.setPass("akash@123");
		obj.setRecov("akash@123");
		obj.setaltEmail("akashaj547@gmail.com");
		obj.setMobilenum("123456789");
//		obj.setClick();
//		obj.setSq("What is your favorite food?");
//		obj.setAns("maggie");
//		obj.setMother("amma");
		obj.setCrte();
		
	}

}
