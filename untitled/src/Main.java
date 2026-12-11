import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);
        int n = scanner.nextInt();
        int[] arr = new int[n];
        for(int i = 0; i < arr.length; i++){
            arr[i] = scanner.nextInt();
        }
        for(int i = arr.length - 1; i > 0; i--){
            for(int j = 0 ; j < i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j + 1] = temp;
                }
            }
        }
        for(int i = 0; i < arr.length; i++){
            System.out.println(arr[i] + " ");;
        }
        System.out.println(arr.length);







        //        Scanner scanner = new Scanner (System.in);
//        int a = scanner.nextInt();
//        scanner.nextLine();
//        System.out.println(a + 10);
//        String s = scanner.nextLine();
//        System.out.println(s);




//        float c = 5.56f;
//        double v = 5.56;
//        boolean isActivated = true;
//        isActivated = false;
//        String name = "Ren";
//        char d = 'd';
//
//        int[] arr = {1,2,3,4,5,6};
//        int[] arr1 = new int[6];
//        int a = 5;
//        int b = 7;
//        if (a < b){
//            System.out.println("a is less");
//        }else if (a > b){
//            System.out.println("a is bigger");
//        }else{
//            System.out.println("they are equal");
//        }
//        int[] arr = {1,3,4,7,2};
//        for(int i = 0; i < arr.length; i++){
//            System.out.println(arr[i] + " ");
//        }





    }
}


