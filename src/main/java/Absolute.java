import java.util.Scanner;

public class Absolute {
    public static double abs(double a){
        if(a < 0.0){
            return -a;
        }
        return a;
    }

    // Check if the input is a prime number
    public static boolean isPrime(int N){
        if(N < 2) return false;
        for(int i = 2; i*i <= N; i++){
            if(N % i == 0){
                return false;
            }
        }
        return true;
    }

    // Square root
    public static double sqrt(double c){
        if(c < 0) return Double.NaN;
        double err = 1e-15;
        double t = c;
        while(Math.abs(t - c/t) > err * t){
            t = (c/t + t) / 2.0;
        }
        return t;
    }

    // Hypotenuse of a right triangle
    public static double hypotenuse(double a, double b){
        return Math.sqrt(a*a + b*b);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number a: ");
        double a = sc.nextDouble();
        System.out.println("Enter number b: ");
        double b = sc.nextDouble();
//        System.out.println(abs(a));
//        System.out.println(isPrime((int)a));
//        System.out.println(sqrt(a));
        System.out.println(hypotenuse(a, b));
    }
}
