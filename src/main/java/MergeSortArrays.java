import java.util.Arrays;

public class MergeSortArrays {
    public static int[] sortTwoArrays(int[] arrOne, int[] arrTwo){
        int a = arrOne.length;
        int b = arrTwo.length;
        int[] mergeSort = new int[a + b];

        int i = 0, j = 0, k = 0;

        // Merge while both arrays have elements
        while(i < a && j < b){
            if(arrOne[i] < arrTwo[j]){
                mergeSort[k] = arrOne[i];
                i++; k++;
            }else {
                mergeSort[k] = arrTwo[j];
                j++; k++;
            }
        }
        // Copy remaining elements from arr 1
        while(i < a){
            mergeSort[k++] = arrOne[i++];
        }

        // Copy remaining elements from arr 2
        while(j < b){
            mergeSort[k++] = arrTwo[j++];
        }
        return mergeSort;
    }

    public static void main(String[] args) {
        int[] arr1 = {1, 4 ,2, 22, 12};
        int[] arr2 = {5, 9 , 7, 42, 82};

        int[] result = sortTwoArrays(arr1, arr2);
        Arrays.sort(result);
        System.out.println("Two arrays are merge sorted: " + Arrays.toString(result));
    }
}
