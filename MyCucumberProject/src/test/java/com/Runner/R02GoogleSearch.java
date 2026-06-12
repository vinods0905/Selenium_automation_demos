package com.Runner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

//features path should be from properties we have to select from src

@RunWith(Cucumber.class)
@CucumberOptions(features = {
		"src/test/resources/MyCucumberProject/MyCucumberProject/F02GoogleSearch.feature" }, glue = { "com.StepDef" })
public class R02GoogleSearch {

}
