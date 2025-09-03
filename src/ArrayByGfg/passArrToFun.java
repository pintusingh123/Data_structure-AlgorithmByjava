package ArrayByGfg;


public class passArrToFun {
  public static void main(String[] args) {
    // reverse in a array
    int[] arr = { 1, 2, 3, 4, 5 };
    int[] arr2 = new int[arr.length];

    for (int i = 0; i < arr.length; i++) {

      arr2[i] = arr[arr.length - 1 - i]; //for  set reverse order
    }
   // print(arr2); // for calling print fun 


  }
  public static void print(int[] arr) {
     // for printing 
    for (int i = 0; i < arr.length; i++) {
      System.out.print(arr[i] + " ");
    }

  }

}
