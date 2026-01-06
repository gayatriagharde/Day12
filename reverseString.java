
public class reverseString {
    public static void main(String[] args) {
//       System.out.println("Using length() ");
//        String s = "java";
//        String r = "";
//
//        for (int i = 0; i < s.length(); i++) //0,1,2,3
//        {
//
//            // prepend each character
//            r = s.charAt(i) + r;
//            System.out.println(r);//avaj
//        }

//        System.out.println("USING TOCHARARRAY()" );
//        String name = "India";
//
//        // Using toCharArray to copy elements
//        char[] arr = name.toCharArray(); //
//
//        for (int i = arr.length - 1; i >= 0; i--)  //i=5
//            System.out.print(arr[i]);    //a,i,d,n,i

        System.out.println("Using Stringbuilder() ");
        String s = "Bharat";

        // Object Initialised
        StringBuilder res = new StringBuilder();

        // Appending elements of s in res
        res.append(s);

        // reverse StringBuilder res
        res.reverse();

        // print reversed String
        System.out.println(res);
    }
}