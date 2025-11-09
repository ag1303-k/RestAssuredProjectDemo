package com.apiframework.tests;

import com.apiframework.services.BaseService;
import org.testng.annotations.BeforeSuite;

/**
 * BaseTest - Base class for all test classes
 * Contains setup and teardown methods
 */
public class BaseTest {

    /**
     * Setup method - runs once before all tests in the suite
     */
    @BeforeSuite
    public void setUp() {
        System.out.println("Setting up test environment...");
        BaseService.init();
        System.out.println("Test environment setup complete!");
    }
}

