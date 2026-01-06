public class paildrome {
    // Method to check if a string is a palindrome
//    public static boolean isPalindrome(String s)
//    {
//
//        // Convert string to lowercase for
//        // case-insensitive comparison
//        s = s.toLowerCase();
//
//        // Reverse the string
//        String rev = "";
//        for (int i = s.length() - 1; i >= 0; i--) {
//            rev = rev + s.charAt(i);
//        }
//
//        // Compare the original string with
//        // the reversed string
//        return s.equals(rev);
//    }
    public static void main(String[] args) {
        // Input string
//        String s = "level";
//
//        // Check if the string is a palindrome
//        boolean res = isPalindrome(s);
//
//        // Print the result with enhanced output
//        if (res) {
//            System.out.println('"' + s + '"' + " is a palindrome.");
//        } else {
//            System.out.println('"' + s + '"' + " is not a palindrome.");
//        }

        String s = "madam";
        boolean isPalindrome = true;

        int i = 0, j = s.length() - 1;
        while (i < j) {
            if (s.charAt(i) != s.charAt(j)) {
                isPalindrome = false;
                break;
            }
            i++;
            j--;
        }

        System.out.println(isPalindrome ? "Palindrome" : "Not Palindrome");
    }
}
