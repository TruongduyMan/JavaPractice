public class VarArgDemo {
    public static void printMax(double... number){
        if(number.length == 0){
            System.out.println("No argument passed");
        }

        double result = number[0];
        for (int i = 1; i < number.length; i++){
            if(number[i] > result){
                number[i] = result;
            }
        }
        System.out.println("The max value is: " + result);
    }

    public static void main(String[] args) {
        printMax();
        printMax(1, 2, 3);
        printMax(1, 11, 2, 3, 2, 67);
    }
}
