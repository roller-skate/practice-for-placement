import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		Scanner sc = new Scanner(System.in);
		boolean pres = false;
		
		
		int n = sc.nextInt();
		int k = sc.nextInt();
		
		int[] arr = new int[n];
		for(int i =0; i <n ;i++){
		    arr[i] = sc.nextInt();
		    if (arr[i] == k){
		        pres= true;
		    }
		}
		
		if(pres){
		    System.out.println("yes");
		}
		else{
		    System.out.println("no");
		}
		
		

	}
}
