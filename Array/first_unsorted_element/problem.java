package Array.first_unsorted_element;

public class problem {
    static int firstUnsortedElement(int arr[]) {
        
        for(int i = 0; i < arr.length; i++) {
            if (arr[i] < arr[i+1]) {
                
            } else {
                return arr[i+1];
            }
        }

        return 0;
    }

    public static void main(String[] args) {
        int arr[] = {1, 2, 3, 5, 4, 6};
        System.out.println(firstUnsortedElement(arr));
    }
}
