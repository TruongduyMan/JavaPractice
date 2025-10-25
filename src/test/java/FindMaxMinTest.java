import org.junit.Test;

import static org.junit.jupiter.api.Assertions.*;

public class FindMaxMinTest {
    @Test
    public void correctMaxNumber(){
        var findMaxMin = new FindMaxMin();
        assertEquals(10, findMaxMin.maxNumber(5, 10));
    }

    @Test
    public void incorrectMaxNumber(){
        var findMaxMin = new FindMaxMin();
        assertEquals(0, findMaxMin.maxNumber(0, 0));
        assertEquals(-5, findMaxMin.maxNumber(-5, -10));
        assertEquals(7, findMaxMin.maxNumber(7, 7));
        assertEquals(15, findMaxMin.maxNumber(15, -15));
    }

}