import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		Scanner sc = new Scanner(System.in);
		String inp = sc.next();
		char find = sc.next().charAt(0);
		
		int pos = -1;
		
		for(int i =0; i< inp.length(); i++){
		    if(inp.charAt(i) == find){
		        pos = i;
		        break;
		    }
		}
		
		if(pos != -1){
		    System.out.println(pos);
		}
		else{
		    System.out.println("-1");
		}

	}
}
