package Array.search_element;

public class problem1 {
    static String findElement(int[] arr, int target) {
        
        for(int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return target + " fount at index " + i ;
            }
        }

        return "Target not found";
    }


    public static void main(String[] args) {
        int[] arr = {5, 6, 8, 2, 3, 5};
        int target = 3;

        System.out.println(findElement(arr, target));
    }
}
