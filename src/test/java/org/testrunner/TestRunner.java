package org.testrunner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
		
		features = "./Src/test/resources/feature/Login.feature",
		glue = "org.stepdefinitions",
		publish = true,
		plugin = {"pretty","html:target/outpu.html",
				"junit:target/output.xml"
						
		},
		dryRun = false,
		tags = "@sanity"
		
		
		
		
		)








public class TestRunner {

}
