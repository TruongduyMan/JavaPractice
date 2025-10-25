public class TwoDimensionArray {
    public static void main(String[] args) {
        int[][] twoDimensionArray = {{1, 2, 3}, {2, 3, 4}, {3, 4, 5}};

        for(int i = 0; i < 3; i++){
            for(int j = 0; j < 3; j++){
                System.out.print(twoDimensionArray[i][j] + "\t");
            }
            System.out.println();
        }
    }
}
