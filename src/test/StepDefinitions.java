import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;


import static org.junit.jupiter.api.Assertions.assertEquals;


public class StepDefinitions {

    private NumberType numberType;

    @Before
    public void setUp() {
        numberType = new NumberType();
    }

    @Given("A number {int}")
    public void a_number(int int1) {
        numberType.setNumber(int1);
        System.out.println("Received number: " + int1);
    }


    @Then("The result should be {word}")
    public void the_result_should_be(String result) {
        assertEquals(numberType.isOdd().toString(), result);
    }
}
