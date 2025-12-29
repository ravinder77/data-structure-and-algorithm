package Recursion;

public class RecursionQuestions {

    public static void main(String[] args) {
        System.out.println(numberOfSteps(8));

    }

    // print number from n to 1
     public static void printReverse(int n){
        if(n == 0){
            return;
        }
         System.out.println(n);
         printReverse(n - 1);

     }

    // Fibonacci sequence
    public static int fib(int n) {
        if (n <= 1) return n;
        return  fib(n - 1) + fib(n - 2);
    }


    public static int sumNaturalNumbers(int n) {
        if (n <= 0) return 0;
        return n + sumNaturalNumbers(n - 1);
    }


    // count digits in a number
    public static int countDigitsIterative(int n) {
        int count = 0;
        while(n > 0){
            n = n / 10;
            count++;
        }
        return count;
    }

    public static int countDigits(int n) {
        if (n == 0) return 0;
        return 1  + countDigits(n / 10);
    }


    // sum of digits in a number
    public static int sumDigitsIterative(int n) {
        int sum = 0;
        while (n > 0) {
            sum += n % 10;
            n = n / 10;
        }
        return sum;
    }

    public static int sumDigits(int n) {
        if (n == 0) return 0;
        return n % 10 + sumDigits(n / 10);
    }

    // factorial
    public static int factorial(int n) {
        if (n == 1) return 1;
        return n * factorial(n - 1);
    }

    // reverser a number = 1345 => 5431
    public static int reverse(int n) {
        if(n  == 0) return 0;
        int digits = (int)Math.log10(n) + 1;
        return reverseHelper(n, digits);

    }

    // reverser helper
    public static int reverseHelper(int n,  int digits) {
        if (n % 10 == n){
            return n;
        }
        int remainder = n % 10;
        return remainder * (int)Math.pow(10, digits - 1) + reverseHelper(n/10, digits - 1);
    }

    // reverse a string
    public static String reverseString(String str) {

        if(str == null || str.isEmpty()){
            return str;
        }
        return reverseString(str.substring(1)) + str.charAt(0);
    }

    // palindrome
    public static boolean isPalindrome(String str) {
        if (str == null || str.isEmpty()){
            return false;
        }

        return str.equals(reverseString(str));
    }

    // count zeros
    public static int countZeros(int n) {
        if (n == 0) return 0;
        int count = 0;
        int remainder = n % 10;
        if (remainder == 0){
            count++;
        }
        return count + countZeros(n / 10);
    }

    // number of steps to reduce a number to zero
    public static int numberOfSteps(int n) {
        if (n == 0) return 0;
        int count = 0;

        if( n % 2 == 0) {
            n =  n / 2;
            count++;
        } else {
            n = n - 1;
            count++;
        }
        return count + numberOfSteps(n);

    }

}
