import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class CalculationTest {

    @Test
    public void testPositiveNumbers() {
        assertEquals(4, Calculation.findMax(new int[]{1,2,3,4}));
    }

    @Test
    public void testNegativeNumbers() {
        assertEquals(-1, Calculation.findMax(new int[]{-12,-1,-3,-4}));
    }

    @Test
    public void testMixedNumbers() {
        assertEquals(10, Calculation.findMax(new int[]{-5,10,3,0}));
    }
}
