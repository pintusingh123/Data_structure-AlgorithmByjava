package ArrayByGfg;

public class Presortfun {

	/
	  public static void main(String[] args) {
	    int[] arr = { 1, 2, 4, 6, 9, 8 };
	    // int[] arr2 = new int[arr.length];
	    for (int i = 0; i < arr.length; i++) {
	      if (i % 2 != 0) {
	        arr[i] = arr[i] * 2;
	      } else {
	        arr[i] = arr[i] + 10;
	      }
	    }

	    for (int i = 0; i < arr.length; i++) {
	      System.out.print(arr[i] + " ");
	    }
	  }
	}

