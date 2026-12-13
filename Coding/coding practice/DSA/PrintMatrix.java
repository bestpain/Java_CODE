package DSA;

public class PrintMatrix {
    public static void main(String[] args) {
        int[] matrix = {1, 2, 3, 4, 5, 6, 7, 8, 9};
        printMatrix(matrix);
    }

    public static void printMatrix(int[] input) {
        int length = input.length;
        int size = (int) Math.sqrt(length);

        for (int row = 0; row < size; row++) {
            for (int column = 0; column < size; column++) {
                System.out.print(input[row * size + column] + " ");
            }
            System.out.println();
        }
    }
}
