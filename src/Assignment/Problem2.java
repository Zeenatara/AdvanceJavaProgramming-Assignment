package Assignment;

import java.util.Arrays;
import java.util.Scanner;

public class Problem2 {

    public static int solve(int[] arr, int k) {

        int n = arr.length;

        for (int i = 1; i < n; i++) {

            if (arr[i] % k != arr[0] % k) {
                return -1;
            }
        }

        int[] dividedArray = new int[n];

        for (int i = 0; i < n; i++) {
            dividedArray[i] = arr[i] / k;
        }

        Arrays.sort(dividedArray);

        int median = dividedArray[n / 2];

        int operations = 0;

        for (int value : dividedArray) {
            operations = operations + Math.abs(value - median);
        }

        return operations;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter value of k: ");
        int k = sc.nextInt();

        int answer = solve(arr, k);

        System.out.println("Minimum operations = " + answer);

        sc.close();
    }
}