package ArrayByGfg;

public class Twosum {


public static void main(String[] args) {
  int[] arr = {1,2,-3,5,7,-2};
  int target = 53;
  boolean found = false ;
  for(int i = 0; i<arr.length ; i++){

    for(int j = i+1; j<arr.length ; j++){

      if(arr[i] + arr[j] == target){
        System.out.println("target" + target + " is equel of " + arr[i] + " , " + arr[j]);
        found = true;
      }
    }
  }
  if(!found){
    System.out.println("No pair found with sum " + target);
  }
}
}

