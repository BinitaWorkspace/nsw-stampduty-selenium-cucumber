package com.example.nsw.runner;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

import static io.cucumber.junit.platform.engine.Constants.*;

@Suite
@SelectClasspathResource("features")
@ConfigurationParameter(
    key = GLUE_PROPERTY_NAME,
    value = "com.example.nsw"   // ✅ parent package for steps + hooks
)
@ConfigurationParameter(
    key = PLUGIN_PROPERTY_NAME,
    value =
        "pretty," +
        "html:target/cucumber-reports/cucumber.html," +   
        "json:target/cucumber-reports/cucumber.json," +   
        "junit:target/cucumber-reports/cucumber.xml," +   
        "timeline:target/cucumber-reports/timeline"       
)
public class RunCucumberTest {
}
