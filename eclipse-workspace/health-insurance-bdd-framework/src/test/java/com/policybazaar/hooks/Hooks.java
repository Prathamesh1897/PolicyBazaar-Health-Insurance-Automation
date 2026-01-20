package com.policybazaar.hooks;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import com.policybazaar.utils.BaseClass;

public class Hooks {

	@Before
    public void setUp() {
        BaseClass.getDriver();
    }

    @After
    public void tearDown() {
        BaseClass.quitDriver();
    }
}
