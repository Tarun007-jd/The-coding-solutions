# Greatest of Three Numbers

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given three integers **a**, **b**, and **c**, print the greatest number among them followed by a newline character.

 **Examples:** 

```
Input: a = 10, b = 3, c = 2
Output: 10
Explanation: 10 is greatest among the three 
``` ```
Input: a = -4, b = -3, c = -2
Output: -2
Explanation: -2 is greatest among the three
```

## Solution

**Language:** Java  
**Runtime:** 0.07 s  
**Memory:** N/A  
**Submitted:** 2027-01-02T04:39:38.434Z  

```java
import java.util.Scanner;

class GFG {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        // code here
        if(a>b && a>c){
            System.out.print(a);
        }else if(b>a && b>c){
            System.out.print(b);
        }else{
            System.out.print(c);
        }
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/greatest-of-three-numbers2520/1)