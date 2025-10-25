import java.util.Scanner;

public class LargestElement {
    public static int findLargest(int[] arr){
        // Return if there is no array input
        if(arr == null || arr.length == 0){
            throw new IllegalArgumentException("Array is null or empty");
        }
        int max = arr[0];
        for(int i = 0; i < arr.length; i++){
            if(arr[i] > max){
                max = arr[i];
            }
        }
        return max;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter elements of an array: ");
        int elements = sc.nextInt();

        int[] arr = new int[elements];
        for(int i = 0; i < elements; i++){
            arr[i] = sc.nextInt();
        }
        int largest = findLargest(arr);
        System.out.println("The largest element is: " + largest);
    }
}
