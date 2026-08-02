package Array.countZerosAndOnes;

public class problem {
    static int[] countZerosAndOnes(int arr[]) {
        int Zeros = 0;
        int Ones = 0;

        for(int i = 0; i < arr.length; i++) {
            if(arr[i] == 0) {
                Zeros++;
            } else if(arr[i] == 1) {
                Ones ++;
            }
        }

        int ans[] = {Zeros, Ones};
        return ans;
    }

    public static void main(String[] args) {
        int arr[] = {0, 0, 1, 0, 1, 1, 1, 0, 0, 1, 0};
        int ans[] = countZerosAndOnes(arr);

        System.out.println("Zeros: " + ans[0]);
        System.out.println("Ones: " + ans[1]);
    }
}
