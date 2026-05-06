package Assignment;

import java.util.HashSet;
import java.util.Scanner;

public class Problem1 {

    public static int solve(String s) {

        int n = s.length();

        String circularString = s + s;

        HashSet<Character> uniqueChars = new HashSet<>();

        int left = 0;
        int currentSum = 0;
        int maxSum = 0;

        for (int right = 0; right < circularString.length(); right++) {

            char currentChar = circularString.charAt(right);

            while (uniqueChars.contains(currentChar) || right - left + 1 > n) {

                char leftChar = circularString.charAt(left);

                currentSum = currentSum - getCharValue(leftChar);
                uniqueChars.remove(leftChar);

                left++;
            }

            uniqueChars.add(currentChar);
            currentSum = currentSum + getCharValue(currentChar);

            maxSum = Math.max(maxSum, currentSum);
        }

        return maxSum;
    }

    public static int getCharValue(char ch) {
        return ch - 'a' + 1;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter string: ");
        String s = sc.next();

        int answer = solve(s);

        System.out.println("Maximum sum = " + answer);

        sc.close();
    }
}