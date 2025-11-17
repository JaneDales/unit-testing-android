package test.karina.mobileapp.exercise1;

import org.junit.Before;
import org.junit.Test;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;

public class NegativeNumberValidatorTest {

    NegativeNumberValidator SUT;

    @Before
    public void setup() {
        SUT = new NegativeNumberValidator();
    }

    @Test
    public void negativeNumber_returnsTrue() {
        boolean result = SUT.isNegative(-1);
        assertThat(result, is(true));
    }

    @Test
    public void zero_returnsFalse() {
        boolean result = SUT.isNegative(0);
        assertThat(result, is(false));
    }

    @Test
    public void positiveNumber_returnsFalse() {
        boolean result = SUT.isNegative(1);
        assertThat(result, is(false));
    }
}
