package steps;

import io.cucumber.java.en.Given;

public class StepDefs {

    @Given("I print a message")
    public void i_print_a_message() {
        System.out.println("Cucumber is working fine!");
    }
}
