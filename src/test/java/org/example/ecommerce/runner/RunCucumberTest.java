package org.example.ecommerce.runner;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features")
@ConfigurationParameter(key = "cucumber.glue", value = "org.example.ecommerce.steps")
@ConfigurationParameter(key = "cucumber.plugin", value = "pretty,html:target/cucumber-reports.html")
public class RunCucumberTest {
}
