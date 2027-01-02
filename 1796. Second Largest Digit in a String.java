public class Solution {

    public static int secondlargestdigit(String s) {

        String digits = s.replaceAll("[^0-9]", "");

        int largest = -1;
        int secondlargest = -1;

        for (int i = 0; i < digits.length(); i++) {

            int digit = digits.charAt(i) - '0';

            if (digit > largest) {
                secondlargest = largest;
                largest = digit;
            }
            else if (largest > digit && digit > secondlargest) {
                secondlargest = digit;
            }
        }

        return secondlargest;
    }

    public static void main(String[] args) {

        String s = "dfa12321afd";

        int result = secondlargestdigit(s);

        System.out.println("Second largest element: " + result);
    }
}
