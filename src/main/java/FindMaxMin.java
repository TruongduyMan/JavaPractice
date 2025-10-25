import java.util.Arrays;
import java.util.Scanner;

public class FindMaxMin {
    public static int maxNumber(int a, int b) {
        int max = 0;
        if (a > b) {
            max = a;
        } else {
            max = b;
        }
        return max;
    }

    public static int minNumber(int a, int b) {
        int min = 0;
        if (a < b) {
            min = a;
        } else {
            min = b;
        }
        return min;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a: ");
        int a = sc.nextInt();
        System.out.println("Enter b: ");
        int b = sc.nextInt();
        /*int max, min;
        if(a > b){
            max = a;
            min = b;
        }else {
            max = b;
            min = a;
        }
        */
        System.out.println("Max number is: " + maxNumber(a, b));
        System.out.println("Min number is: " + minNumber(a, b));

    }
}
