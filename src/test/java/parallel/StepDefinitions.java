package parallel;

import io.cucumber.java.BeforeStep;
import io.cucumber.java.en.Given;

public class StepDefinitions {

	@Given("Step from {string} in {string} feature file")
	public void step(String data, String file) {
		System.out.format("Thread ID - %2d - %s from %s feature file.\n",
		Thread.currentThread().getId(), data,file);
	}
}