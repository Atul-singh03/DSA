import java.util.Scanner;

public class LargestElement {

    private static String findLargest(int [] arr){
        int max  = arr[0];
        for(int i = 0 ; i<arr.length ; i++){
            max  = Math.max(arr[i], max);
        }

        return Integer.toString(max);
    }

    static void main() {
        Scanner sc = new Scanner(System.in);

        int [] arr = new int [10];
        for(int i =0 ; i< arr.length ; i++){
            System.out.println("enter the number :");
            arr[i] = sc.nextInt();

        }


        System.out.println("the largest is :" + findLargest(arr));

    }



}
