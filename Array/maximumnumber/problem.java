package Array.maximumnumber;

public class problem {
    static int maximummElement(int[] arr) {
        int max = arr[0];

        for(int i = 0; i < arr.length; i++) {
            if (max < arr[i]) {
                max = arr[i];
            }
        }

        return max;
    }

    public static void main(String[] args) {
        int[] arr = {12, 56, 25, 23, 66, 82, 65};

        System.out.println(maximummElement(arr));
    }
}
