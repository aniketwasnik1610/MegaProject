package steps;

import base.BaseTest;
import io.cucumber.java.After;
import io.cucumber.java.Before;

import java.io.FileInputStream;
import java.util.Properties;

public class Hooks {

    private static Properties config = new Properties();

    static {
        try {
            config.load(new FileInputStream("src/test/resources/config.properties"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Before("@ui")
    public void setup() throws Exception {
        BaseTest.initializeDriver(
                config.getProperty("browser"),
                config.getProperty("grid.url")
        );
    }

    @After("@ui")
    public void tearDown() {
        BaseTest.quitDriver();
    }
}