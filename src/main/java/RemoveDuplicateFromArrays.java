import java.util.Arrays;
import java.util.HashSet;

public class RemoveDuplicateFromArrays {
    // Using stream API
    public static int[] removeDuplicateInAnArrayUsingStream(int[] arr){
        return Arrays.stream(arr).distinct().toArray();
    }

    // Using hash set
    public static int[] removeDuplicateInAnArray(int[] arr){
        HashSet<Integer> uniqueElement = new HashSet<>();
        for (int element: arr){
            uniqueElement.add(element); // Duplicate are automatically
        }
        // Convert the hash set into an array
        int[] result = new int[uniqueElement.size()];
        int i = 0;
        for (int element: uniqueElement){
            result[i] = element;
            i++;
        }
        return result;
    }

    public static void main(String[] args) {
        int[] originalArr = {1, 3, 3, 5, 6, 32, 7, 22, 32};
        int[] uniqueArray = removeDuplicateInAnArray(originalArr);
        int[] result = removeDuplicateInAnArrayUsingStream(originalArr);
        Arrays.sort(uniqueArray);
        System.out.println("Original array: " + Arrays.toString(originalArr));
        System.out.println("Duplicate elements have been removed: " + Arrays.toString(uniqueArray));
        System.out.println("Duplicate elements have been removed (Using stream API): " + Arrays.toString(result));
    }
}
