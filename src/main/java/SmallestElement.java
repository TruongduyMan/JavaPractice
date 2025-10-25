import java.util.Scanner;

public class SmallestElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array");
        int size = sc.nextInt();
        int[] arr = new int[size];
        System.out.println("Enter " + size + " element");
        for(int i = 0; i < size; i++){
            arr[i] = sc.nextInt();
        }
        int min = findSmallest(arr);
        System.out.println("The minimize element is: " + min);
    }

    public static int findSmallest(int[] arr){
        if(arr == null || arr.length == 0){
            throw new IllegalArgumentException("Array is null or empty");
        }
        int smallest = arr[0];
        for(int i = 1; i < arr.length; i++){
            if(arr[i] < smallest){
                smallest = arr[i];
            }
        }
        return smallest;
    }
}
