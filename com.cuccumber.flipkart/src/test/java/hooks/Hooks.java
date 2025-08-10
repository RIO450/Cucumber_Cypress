package hooks;

import base.BaseTest;
import io.cucumber.java.Before;
import io.cucumber.java.After;

public class Hooks {

    @Before
    public void setup() {
    	System.out.println("Driver initialized");
        BaseTest.initializeDriver(); 
        // initialize WebDriver before each scenario
    }

    @After
    public void teardown() {
        BaseTest.quitDriver();        // quit WebDriver after each scenario
    }
}
