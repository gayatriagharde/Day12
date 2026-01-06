public class secondLargest {
    public static void main(String[] args) {
        int[] arr = {4, 1, 7, 3, 9};

        int largest = Integer.MIN_VALUE; //9
        int second = Integer.MIN_VALUE;  //7

        for (int n : arr) {
            if (n > largest) { //4>9
                second = largest;
                largest = n;
            } else if (n > second && n != largest) {  //4>7 && 4!=9
                second = n;
            }
        }

        System.out.println("Second Largest: " + second);
    }
}
