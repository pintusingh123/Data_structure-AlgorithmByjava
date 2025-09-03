package ArrayByGfg;

public class Secmaxele {


	  public static void main(String[] args) {
	    int[] arr = { 1, 2, 3, 4, 5, 7, 10, 11 };
	    int firstmax = Integer.MIN_VALUE;
	    int secondmax = Integer.MIN_VALUE;

	    for (int i = 0; i < arr.length; i++) {
	      if (arr[i] > firstmax) {
	        secondmax = firstmax;
	        firstmax = arr[i];
	      } else if (arr[i] > secondmax && arr[i] < firstmax) {
	        secondmax = arr[i];
	      }
	    }

	    System.out.println(firstmax);
	    System.out.println(secondmax);
	  }
	}

