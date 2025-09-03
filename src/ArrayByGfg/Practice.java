package ArrayByGfg;


import java.util.Scanner;
  // print array nagative value
    // process ---->
    // 1 take array size by user
    // 2 create array
    // 3 take array element from user
    // 4 check negative element 
public class Practice {
  public static void main(String[] args) {
  
    Scanner sc = new Scanner(System.in);
    System.out.print("ENter array size : ");
    int n = sc.nextInt();
    int[] arr = new int[n];
    System.out.println();
    
    System.err.println("Enete array ele by user : ");
    for (int i = 0; i < arr.length; i++) {
      arr[i] = sc.nextInt();
    }
    // create for loop and chacking nagative ele and print it all nagtives
    int i = 0;
    while (i < n) {
      if (arr[i] < 0) {
        System.out.print(arr[i] + " ");
      } 
      i++;
    }
  }
}
