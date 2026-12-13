package DSA;

public class ArrayJumping {
    public static void main(String[] args) {
        int[] arr = {2, 3, 1, 1, 4};
        System.out.println(arrayJumping(arr));
    }

    public static boolean arrayJumping(int[] input) {


        int farthestIndex = 0;
        int lastIndex = input.length -1;

        for(int i=0; i<input.length; i++) {
            if(i > farthestIndex) return false;

            farthestIndex = Math.max(farthestIndex , i+input[i]);

            if(farthestIndex >= lastIndex) return true;
        }

        return false;
    }
}
