package Array.maximumnumber;

public class math_max {
    public static void main(String[] args) {
        int[] arr = {15, 25, 65, 25, 85, 66, 98, 55};
        int max = arr[0];

        for(int i = 0; i < arr.length; i++) {
            max = Math.max(max, arr[i]);
        }

        System.out.println(max);
    }
}
