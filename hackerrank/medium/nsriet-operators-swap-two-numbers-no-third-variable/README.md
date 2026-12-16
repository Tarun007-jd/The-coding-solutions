# NSRIET - Operators – Swap Two Numbers

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Write a program to swap two numbers using arithmetic operators only (no third variable).

 **Input Format** 

Input consists of 2 integers.

 **Constraints** 

NA

 **Output Format** 

Refer sample input and output for formatting specifications.

 **Sample Input 0** 

```
10
25

```

 **Sample Output 0** 

```
After swapping, first number is 25 and second number is 10

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-16T08:24:50.767Z  

```java
import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
       Scanner sc=new Scanner(System.in);
       int a=sc.nextInt();
       int b=sc.nextInt();
       System.out.println("After swapping, first number is "+b+" and second number is "+a);
    }
}

```

---

[View on HackerRank](https://www.hackerrank.com/challenges/nsriet-operators-swap-two-numbers-no-third-variable/problem)