public class duplicate {
    public static void main(String[] args) {
        int[] arr = {1, 2, 4, 2, 5, 1};

        for (int i = 0; i < arr.length; i++) //0,1,2
        {
            for (int j = i + 1; j < arr.length; j++) //1,2,3,4 //4  //
            {
                if (arr[i] == arr[j]) { //1==2, 1==4,1==2,1==5,1==1 //2==4,2==2,2==5,2==1
                    System.out.println("Duplicate: " + arr[i]); //1,2
                    break;
                }
            }
        }
    }
}
