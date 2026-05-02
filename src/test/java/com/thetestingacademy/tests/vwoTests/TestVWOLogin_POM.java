package com.thetestingacademy.tests.vwoTests;

import com.thetestingacademy.base.CommonToAllTests;
import com.thetestingacademy.driver.DriverManager;
import com.thetestingacademy.pages.pageObjectModel.LoginPage_POM;
import com.thetestingacademy.utils.PropertyReader;
import org.apache.logging.log4j.LogManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import org.apache.logging.log4j.Logger;


import static java.util.logging.LogManager.*;
import static org.assertj.core.api.Assertions.assertThat;

public class TestVWOLogin_POM extends CommonToAllTests {

    private static final Logger logger = LogManager.getLogger(TestVWOLogin_POM.class);

    @Test
    public void testLoginNegativeVWO() {
        logger.info("Starting the Testcases");
        LoginPage_POM loginPage_pom=new LoginPage_POM(DriverManager.getDriver());
        logger.info("Opening the URL");
       String error_msg_txt=loginPage_pom.loginToVWOInvalidCreds(PropertyReader.readkey("invalid_username"),PropertyReader.readkey("invalid_password"));
        logger.info("Verifying the Username is the" +error_msg_txt);
       assertThat(error_msg_txt).isNotBlank().isNotNull().isNotEmpty();
       Assert.assertEquals(error_msg_txt,PropertyReader.readkey("error_message"));

    }
//    @Test
//    public void testLoginNegativeVWO2() {
//
//        LoginPage_POM loginPage_pom=new LoginPage_POM(DriverManager.getDriver());
//        String error_msg_txt=loginPage_pom.loginToVWOInvalidCreds(PropertyReader.readkey("invalid_username"),PropertyReader.readkey("invalid_password"));
//        Assert.assertEquals(error_msg_txt,PropertyReader.readkey("error_message"));
//
//    }


}
