package ArrayByGfg;


public class SumOfArray {
  public static void main(String[] args) {

    int[] arr = { 1, 2, 3, 4, 5, 8 };
    // print sum of array ele que 1:
    int sum = 0;

    for (int i = 0; i < arr.length; i++) {
      sum = sum + arr[i];
    }
    System.out.println("the sum of arr ele is :  " + sum);
    
    // product of array ele que 2
    int product = 1;
    for (int i = 0; i < arr.length; i++) {
      product *= arr[i];
    }
    System.out.println("product of all array ele is  : " + product);
  }

}
