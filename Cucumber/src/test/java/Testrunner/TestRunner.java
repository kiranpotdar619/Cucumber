package Testrunner;
/*
import org.junit.runner.RunWith;

//import cucumber.api.CucumberOptions;
//import cucumber.api.junit.Cucumber;

//import io.cucumber.*;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
 
    features = "/src/test/resources/Feature",

       glue = {"stepDefinations"},

        plugin = {
        "pretty",
        "html:target/CucumberReport.html",
        "json:target/CucumberReport.json"
    },

        monochrome = true
        )
    // 5. (Optional) tags allow you to run specific scenarios
    // tags = "@smoke"      
        //publish = true  )


public class TestRunner {
    // This class will be EMPTY.
    // We don’t write any code inside.
    // Cucumber + JUnit will automatically read the configurations above
    // and run all matching scenarios.
}


*/


import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

// Use JUnit runner for Cucumber
@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/resources/features",        // load from src/test/resources/features
    glue = {"stepDefinitions"},             // package(s) containing step defs
    plugin = {
        "pretty", 
        "html:target/CucumberReport.html",
        "json:target/CucumberReport.json"
    },
    monochrome = true
)
public class TestRunner {
    // empty - Cucumber + JUnit handle everything
}

