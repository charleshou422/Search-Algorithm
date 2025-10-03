/*
 * Charles Hough
 * 2/17/25
 * Search Algorithm
 * CS 111L
 */
public class SearchAlgorithm {
	
    public static int linearSearch(String[] arr, String target) {
        
        // Your implementation goes here
    	for (int i = 0; i < arr.length; i++) {
    		//Check if target equals element
    		if (arr[i].equals(target)) {
    			return i;
    		}
    	}
        
        return -1; // Return -1 if not found
    }
    

       
    public static int binarySearch(String[] arr, String target) {
        int left = 0;
        int right = arr.length - 1;
        
        while (left <= right) {
        	int mid = left + (right - left) / 2;
        	int cmp = target.compareTo(arr[mid]);
        	//Checks for where target is
        	if (cmp == 0) {
        		return mid;
        	} else if (cmp < 0) {
        		right = mid - 1;
        	} else {
        		left = mid + 1;
        	}
        }
        
        // Your implementation goes here
        
        return -1; // Return -1 if not found
    }

}