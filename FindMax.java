public class FindMax {
    public static int findMax(int[] arr) {
        int max = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }

        return max;
    }

    public static void main(String[] args) {
        int[] nums = {12, 5, 8, 21, 7, 3};
        System.out.println("Maximum number is: " + findMax(nums));
    }
}
