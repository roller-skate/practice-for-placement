# SESO04 - Rating 850

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Linear Search in string

Given a string and a character as input, print the first position of the character in the string if it is present. If the character does not exist in the string, print " **-1** ".

### Input Format
- The first line contains a string.
- The second line contains a single character.
### Output Format
- Print the **first position** (0-based index) of the character in the string if it is present.
- Print " **-1** " if the character is not present in the string.
### Sample 1:
Input
Output
```
HelloHowYouDoing
w
```
```
7
```

## Solution

**Language:** Java  
**Runtime:** 0.07 s  
**Memory:** N/A  
**Submitted:** 2026-12-24T07:44:40.882Z  

```java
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

```

---

[View on CodeChef](https://www.codechef.com/problems/SESO04)