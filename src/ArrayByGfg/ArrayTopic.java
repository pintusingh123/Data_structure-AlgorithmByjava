package ArrayByGfg;


import java.util.Scanner;
public class ArrayTopic {
 public static void main(String[] args) {

   int[] arr = new int[7];
   Scanner sc = new Scanner(System.in);

   for (int i = 0; i < arr.length; i++) {
     System.out.print(arr[i]+" " );
   }
   System.out.println();
   for (int i = 0; i < arr.length; i++) {
     System.out.print("Enter element " + (i + 1) + ": ");
     arr[i] = sc.nextInt();
   }
   
   for (int i = 0; i < arr.length; i++) {
     System.out.print(arr[i]+" ");
   }
 }

}
