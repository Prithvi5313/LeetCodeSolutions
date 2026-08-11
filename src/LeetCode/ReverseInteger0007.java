//Given a signed 32-bit integer x, return x with its digits reversed. If reversing x causes the value to go outside the signed 32-bit integer range [-231, 231 - 1], then return 0.
//
//        Assume the environment does not allow you to store 64-bit integers (signed or unsigned).
//
//
//
//        Example 1:
//
//        Input: x = 123
//        Output: 321
//        Example 2:
//
//        Input: x = -123
//        Output: -321
//        Example 3:
//
//        Input: x = 120
//        Output: 21
//
//
//        Constraints:
//
//        -231 <= x <= 231 - 1
package LeetCode;
import java.util.Scanner;
public class ReverseInteger0007 {

    public static int reverse(int x) {

        int result = 0;

        while (x != 0) {

            // Get last digit
            int digit = x % 10;

            // Remove last digit
            x = x / 10;

            // Check overflow BEFORE result * 10
            if (result > Integer.MAX_VALUE / 10 ||
                    (result == Integer.MAX_VALUE / 10 && digit > 7)) {
                return 0;
            }

            if (result < Integer.MIN_VALUE / 10 ||
                    (result == Integer.MIN_VALUE / 10 && digit < -8)) {
                return 0;
            }

            // Add digit
            result = result * 10 + digit;
        }

        return result;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter x: ");
        int x = sc.nextInt();



        int answer = reverse(x);

        System.out.println("Output: " + answer);

        sc.close();
    }
}

