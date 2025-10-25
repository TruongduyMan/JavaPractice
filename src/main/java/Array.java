import java.util.Arrays;
import java.util.Random;

public class Array {
    public static void printArray(double[] myList){
        for(int i = 0; i < myList.length; i++){
            System.out.println(myList[i] + " ");
        }
    }
    // Swap arrays
    public static void swapArray(double[] arr){
        int left = 0, right = arr.length - 1;

        while(left < right){
            int temp = (int)arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
    }

    public static void main(String[] args) {
        //Find max value in array
        double[] myList = new double[10];
        double max = myList[0];
        int indexOfMaxValue = 0;
        for(int i = 1; i < myList.length; i++){
            myList[i] = Math.random() * 10;
            if(myList[i] > max){
                max = myList[i];
                indexOfMaxValue = i;
            }
        }
//        printArray(myList);
//        System.out.println(max);
//        System.out.println("Location of the max value in array is: " + indexOfMaxValue);

        double[] arr = {1.2, 4.3, 6.4, 5.7, 3.14, 9.6};
        System.out.println("Original array: ");
        for(double index: arr){
            System.out.print(index + " ");
        }
        swapArray(arr);
        System.out.println("\nSwapped array: ");
        for(double swapIndex : arr){
            System.out.print(swapIndex + " ");
        }
    }
}
