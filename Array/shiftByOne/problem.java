package Array.shiftByOne;

public class problem {
    static void shiftBy1(int arr[]) {
        //store last value in tem
        int n = arr.length;
        int temp = arr[n-1];

        for(int i = n-1; i > 0; i--) {
            //store arr[i-n] value in arr[i]
            arr[i] = arr[i-1]; 
        }

        //store at index 0 temp value
        arr[0] = temp;

    }

    public static void main(String[] args) {
        int arr[] = {10, 20, 30, 40, 50, 60};
        shiftBy1(arr);
        for(int a : arr) {
            System.out.print(a + " ");
        } 
        System.out.println();
    }
}
