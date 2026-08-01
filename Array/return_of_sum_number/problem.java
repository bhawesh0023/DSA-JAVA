package Array.return_of_sum_number;

public class problem {
    static int[] getPosNegSum(int arr[] ) {
        int postiveSum = 0;
        int negativeSum = 0;

        for(int i = 0; i < arr.length; i++) {
            if(arr[i] > 0) {
                postiveSum = arr[i] + postiveSum;
            } else {
                negativeSum = arr[i] + negativeSum;
            }
        }

        int ans[] = {postiveSum, negativeSum};
        return ans;
    }

    public static void main(String[] args) {
        int arr[] = {2, -3, -4, 2, 6, -9, 8, -5, -6};
        int ans[] = getPosNegSum(arr);
        System.out.println("Positive Sum : " + ans[0]);
        System.out.println("Negative Sum : " + ans[1]);
    }
}
