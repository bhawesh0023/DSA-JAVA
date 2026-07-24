package Array.Average_Of_Aaray_Element;


// public class problem1 {
    
//     static double arrayAverage(int[] arr) {
//         double sum = 0;
//         for(int i : arr) {
//             sum += i;
//         }

//         int size = arr.length;
//         double avg = sum / size;

//         return avg;
//     }


//     public static void main(String[] args) {
//         int[] arr = {2, 4, 1, 3};
//         System.out.println(arrayAverage(arr));
//     }
// }

public class problem1 {

    static Double average (int[] arr) {
        //sum of arr / size of arr

        int sum = 0;
        for(int i : arr) {
            sum += i;
        }

        int size = arr.length;
        double avg = sum / size;
        return avg;
    }

    public static void main(String[] args) {
        int[] arr = {2, 4, 6, 8};
        System.out.println(average(arr));
    }


}