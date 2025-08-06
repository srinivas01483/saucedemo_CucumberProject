package StepDefinitions;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
		features="src/test/resources/Features",
glue="StepDefinitions",
tags = "not @first",
plugin = "json:target/cucumber-reports/cucmber.json",
monochrome = true

		
		)
	
	


public class TestRunners
{

	
	
}
