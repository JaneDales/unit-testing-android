package test.karina.mobileapp.example6;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;

import org.junit.Before;
import org.junit.Test;

public class FitnessTrackerTest {

    FitnessTracker SUT;

    @Before
    public void setup() throws Exception {
        SUT = new FitnessTracker();
    }

    @Test
    public void step_totalIncremented() throws Exception {
        SUT.step();
        assertThat(SUT.getTotalSteps(), is(3));
    }

    @Test
    public void runStep_totalIncrementedByCorrectRatio() throws Exception {
        SUT.runStep();
        assertThat(SUT.getTotalSteps(), is(2));
    }
}