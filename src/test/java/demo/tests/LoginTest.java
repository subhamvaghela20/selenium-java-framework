package demo.tests;

import demo.base.baseTest;
import org.testng.annotations.Test;

import demo.pages.LoginPage;

public class LoginTest extends baseTest {

    // This is a test method using TestNG framework, you can run this with TestNG to execute the login test case

    @Test
    public void verifyvalidLogin() {

        setup();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("siddharaj1.vaghela@magentoconnect.us",
            "Mtc@78951515");
        tearDown();
    }
       
    
    // This is a main method without TestNG framework, you can run this to test the login functionality without TestNG

/*     public static void main(String[] args) {

        LoginTest test = new LoginTest();
        test.setup();
        LoginPage loginPage = new LoginPage(test.driver);
        loginPage.login("siddharaj1.vaghela@magentoconnect.us",
            "Mtc@78951515");
        System.out.println("Login Page executed successfully");
        test.tearDown();

    } */
}