package Array.Reverse_array;

public class practice_revesearray {


    static void reverseArray(int arr[]) {
        int n = arr.length;
        int i = 0;
        int j = n - 1;

        while (i <= j) {
            //swap
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;

            i++;
            j--;
        }

        for(int k : arr) {
            System.out.print(k);
        }
    }


    static void shiftby1(int arr[]) {
        int n = arr.length;
        int temp = arr[n-1];

        for(int i = n-1 ; i > 0; i--) {
            arr[i] = arr[i-1];
        }

        arr[0] = temp;


    }


    static void main() {
        int arr[] = {1, 2, 3, 4, 5, 6, 7, 8 ,9 };

//        reverseArray(arr);
        shiftby1(arr);
//        for(int i = 0; i < arr.length; i++){
//            System.out.println(arr[i]);
//        }

        for(int a : arr) {
            System.out.print(a);
        }
    }
}
