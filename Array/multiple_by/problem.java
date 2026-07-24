package Array.multiple_by;

public class problem {
    static int[] multipleArray(int[] arr) {
        int size = arr.length;
        int newArray[] = new int[size];
        
        for(int i = 0; i < size; i++) {
            int element = arr[i];
            int newElement = element * 10;
            newArray[i] = newElement;
        }

        return newArray;
    }

    public static void main(String[] args) {
        int arr[] = { 1, 4, 6, 8};
        int ans[] = multipleArray(arr);

        System.out.println("answer array: ");
        for(int i : ans){
            System.out.println(i);
        }
    }
}
