# Sort List

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given the `head` of a linked list, return  *the list after sorting it in  **ascending order***.

 

 **Example 1:** 

```
Input: head = [4,2,1,3]
Output: [1,2,3,4]

```

 **Example 2:** 

```
Input: head = [-1,5,3,4,0]
Output: [-1,0,3,4,5]

```

 **Example 3:** 

```
Input: head = []
Output: []

```

 

 **Constraints:** 

- The number of nodes in the list is in the range [0, 5 * 104].
- -105 <= Node.val <= 105

 

 **Follow up:**  Can you sort the linked list in `O(n logn)` time and `O(1)` memory (i.e. constant space)?

## Solution

**Language:** Java  
**Runtime:** 14 ms (beats 19.62%)  
**Memory:** 62.1 MB (beats 16.01%)  
**Submitted:** 2026-12-10T16:47:23.507Z  

```java
import java.util.*;

class Solution {
    public ListNode sortList(ListNode head) {
        if (head == null) return null;

        List<Integer> values = new ArrayList<>();
        ListNode curr = head;
        while (curr != null) {
            values.add(curr.val);
            curr = curr.next;
        }

        Collections.sort(values);

        curr = head;
        int i = 0;
        while (curr != null) {
            curr.val = values.get(i++);
            curr = curr.next;
        }

        return head;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/sort-list/)