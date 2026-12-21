package Array.print_extreme_elements;

public class extremeElement {

    static void printAlternative(int arr[]) {
        int n = arr.length;
        int i = 0;
        int j = n-1;
        while (i <= j) {
            if(i == j) {
                System.out.print(arr[i] + " ");
                return;
            } else {
                System.out.print(arr[i] + " ");
                i++;

                System.out.print(arr[j] + " ");
                j--;
            }

        }
    }

    static void main () {

        int arr[] = {10, 20, 30, 40, 50, 60, 70};
        printAlternative(arr);
    }
}
