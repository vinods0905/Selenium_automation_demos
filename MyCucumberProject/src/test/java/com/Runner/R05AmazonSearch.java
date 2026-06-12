package com.Runner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features = {
		"src/test/resources/MyCucumberProject/MyCucumberProject/F05AmazonSearch.feature" }, glue = { "com.StepDef",
				"com.Hooks" })
//insided the glue package name is enough
//we have disable before and after in the hook since it will run the amzon every time kindly enable it 

public class R05AmazonSearch {

}
