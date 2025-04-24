package com.oxiane.oxcafe;

import io.cucumber.core.options.Constants;
import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

import static io.cucumber.core.options.Constants.PLUGIN_PROPERTY_NAME;

/*
@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("/com/oxiane/oxcafe/features")
@ConfigurationParameter(key = Constants.GLUE_PROPERTY_NAME, value = "com.oxiane.oxcafe.steps")
@ConfigurationParameter(key = PLUGIN_PROPERTY_NAME, value = "pretty, html:target/cucumber.html")
 */
public class TrainingSessionTest {
}
