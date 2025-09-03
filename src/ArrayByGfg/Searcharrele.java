package ArrayByGfg;

import java.util.Scanner;
public class Searcharrele {

	  public static void main(String[] args) {
		    int[] arr = { 1, 2, 9, 36, 4, 7, 98, 23 };
		    Scanner sc = new Scanner(System.in);
		    System.out.println("enter ele for searching in a array ");
		    int ele = sc.nextInt();
		    boolean result = searcharrele(arr, ele);
		    if (result) {
		      System.out.println("ele is present in a array");
		    } else {
		      System.out.println("not found ele in a array");
		    }
		  }
		  public static boolean searcharrele(int[] arr, int ele){
		    for(int i = 0; i<arr.length ; i++){
		       if (arr[i] == ele){
		        return true ; //ele found 
		       }
		    }
		    return false; // not found ele in a array 
		  }
		}

