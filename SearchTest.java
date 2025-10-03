import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class SearchTest {

    @Test
    public void testLinearSearch() {
        String[] arr = {"Osage", "Granville", "Blacksville", "Morgantown", "Westover", "Star City", "Worthington"};
        assertEquals(0, SearchAlgorithm.linearSearch(arr, "Osage"));
        assertEquals(3, SearchAlgorithm.linearSearch(arr, "Morgantown"));
        assertEquals(5, SearchAlgorithm.linearSearch(arr, "Star City"));
        assertEquals(6, SearchAlgorithm.linearSearch(arr, "Worthington"));
        assertEquals(-1, SearchAlgorithm.linearSearch(arr, "Evansdale"));
    }
    
    @Test
    public void testBinarySearch() {
        String[] arr = {"Blacksville", "Granville", "Morgantown", "Osage", "Star City", "Westover", "Worthington"};
        assertEquals(0, SearchAlgorithm.binarySearch(arr, "Blacksville"));
        assertEquals(2, SearchAlgorithm.binarySearch(arr, "Morgantown"));
        assertEquals(4, SearchAlgorithm.binarySearch(arr, "Star City"));
        assertEquals(6, SearchAlgorithm.binarySearch(arr, "Worthington"));
        assertEquals(-1, SearchAlgorithm.binarySearch(arr, "Evansdale"));
    }
    
}