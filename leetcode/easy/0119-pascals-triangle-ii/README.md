# Pascal's Triangle II

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an integer `rowIndex`, return the `rowIndexth` (**0-indexed**) row of the **Pascal's triangle**.

In **Pascal's triangle**, each number is the sum of the two numbers directly above it as shown:

 

Original
Java
 **Example 1:** 

```
Input: rowIndex = 3
Output: [1,3,3,1]

```

 **Example 2:** 

```
Input: rowIndex = 0
Output: [1]

```

 **Example 3:** 

```
Input: rowIndex = 1
Output: [1,1]

```

 

 **Constraints:** 

- `0 <= rowIndex <= 33`

 

 **Follow up:** Could you optimize your algorithm to use only `O(rowIndex)` extra space?

## Solution

**Language:** Java  
**Runtime:** 1 ms (beats 71.70%)  
**Memory:** 42.2 MB (beats 16.29%)  
**Submitted:** 2026-12-23T09:27:10.293Z  

```java
class Solution {
    public List<Integer> getRow(int rowIndex) {
        List<Integer> ans = new ArrayList<>();
        ans.add(1);

        for(int i=0;i<rowIndex;i++){
            List<Integer> newRow = new ArrayList<>();
            newRow.add(1);
            for(int j=1;j<ans.size();j++){
                newRow.add(ans.get(j-1) + ans.get(j));
            }
            newRow.add(1);
            ans = newRow;
        }

        return ans;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/pascals-triangle-ii/)