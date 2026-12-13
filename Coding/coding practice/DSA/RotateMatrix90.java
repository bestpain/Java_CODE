package DSA;

import java.util.Arrays;

public class RotateMatrix90 {
    public static void main(String[] args) {
        int[][] matrix = {{5,1,9,11},{2,4,8,10},{13,3,6,7},{15,14,12,16}};
        rotateMatrix90(matrix);
    }

    public static void rotateMatrix90(int[][] input) {
        // transpose
        // swap [row, column] -> [column, row]
        for (int row = 0; row < input.length; row++) {
            for (int column = row + 1; column < input.length; column++) {
                int temp = input[row][column];
                input[row][column] = input[column][row];
                input[column][row] = temp;
            }
        }

        // Step 2: Reverse every row
        for (int i = 0; i < input.length; i++) {

            int left = 0;
            int right = input.length - 1;

            while (left < right) {

                int temp = input[i][left];
                input[i][left] = input[i][right];
                input[i][right] = temp;

                left++;
                right--;
            }
        }

        System.out.println(Arrays.deepToString(input));

    }
}
