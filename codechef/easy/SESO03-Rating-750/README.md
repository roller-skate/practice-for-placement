# SESO03 - Rating 750

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Linear Search in array

Write a program to search for a specific element in an array and print " **Yes** " if the element is present, otherwise print " **No** ".

### Input Format
- The first line contains an integer $n$, the length of the array and $k$, the element to be search.
- The second line contains $n$ space-separated integers representing the elements of the array.
### Output Format
- Print " **Yes** " if the element $k$ is present in the array.
- Print " **No** " if the element $k$ is not present in the array.
### Sample 1:
Input
Output
```
8 1
3 5 1 4 5 6 5 6
```
```
Yes
```
### Sample 2:
Input
Output
```
3 4
1 2 3
```
```
No
```

## Solution

**Language:** Java  
**Runtime:** 0.07 s  
**Memory:** N/A  
**Submitted:** 2026-12-24T07:37:02.047Z  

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

```

---

[View on CodeChef](https://www.codechef.com/problems/SESO03)