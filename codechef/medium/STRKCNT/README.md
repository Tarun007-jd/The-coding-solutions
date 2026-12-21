# STRKCNT

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Streak Count

Tara and Neel are friends who like to read. A **reading streak** is a **run of consecutive days** on which a person read **at least one page** each day. A day on which they read **zero pages** ends the streak.

Over **$N$ consecutive days**, you know how many pages each of them read every day. The **maximum streak** of a person is the **length of their longest reading streak** in these $N$ days (it is $0$ if they never read on any day).

Find out **who has the longer maximum streak**.

### Input Format
- The first line contains a single integer $T$: the number of test cases.
- Each test case is described as follows:
- The first line contains an integer $N$: the number of days.
- The second line contains $N$ space-separated integers $A_1, A_2, \ldots, A_N$, where $A_i$ is the number of pages Tara read on day $i$.
- The third line contains $N$ space-separated integers $B_1, B_2, \ldots, B_N$, where $B_i$ is the number of pages Neel read on day $i$.
### Output Format

For each test case, print on a **separate line** :

- **`TARA`** if Tara has the longer maximum streak,
- **`NEEL`** if Neel has the longer maximum streak,
- **`DRAW`** if both maximum streaks are equal.

You may print each letter in either uppercase or lowercase (for example, `tara`, `Tara` and `TARA` are all accepted).

### Constraints
- $1 \le T \le 10^{5}$
- $1 \le N \le 10^{5}$
- $0 \le A_i, B_i \le 10^{9}$
- The sum of $N$ over all test cases does not exceed $6 \cdot 10^{5}$.
### Sample 1:
Input
Output
```
3
7
4 0 2 9 3 0 1
1 1 0 2 2 2 0
6
0 5 5 5 5 5
8 8 0 8 8 8
5
0 0 7 0 0
3 4 0 0 0
```
```
DRAW
TARA
NEEL
```
### Explanation:
- **Test case 1:** Tara's streaks have lengths $1$ (day $1$), $3$ (days $3$ to $5$) and $1$ (day $7$), so her maximum streak is $3$. Neel's streaks have lengths $2$ (days $1$ to $2$) and $3$ (days $4$ to $6$), so his maximum streak is $3$. It is a draw.
- **Test case 2:** Tara reads on days $2$ to $6$, a streak of $5$ days. Neel's streaks have lengths $2$ (days $1$ to $2$) and $3$ (days $4$ to $6$), so his maximum is $3$. Tara is longer.
- **Test case 3:** Tara's only streak is day $3$, so her maximum is $1$. Neel's longest streak is days $1$ to $2$, with length $2$. Neel is longer.

## Solution

**Language:** Java  
**Runtime:** 1.15 s  
**Memory:** N/A  
**Submitted:** 2026-12-21T14:20:59.870Z  

```java
import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		while(t-- > 0){
		    int n=sc.nextInt();
		    int tarcount=0,tarmax=0;
		    for(int i=0;i<n;i++){
		        if(sc.nextInt()>0){
		            tarcount++;
		            tarmax=Math.max(tarmax,tarcount);
		        }
		        else{
		            tarcount=0;
		        }
		    }
		     int neelcount=0,neelmax=0;
		    for(int i=0;i<n;i++){
		        if(sc.nextInt()>0){
		            neelcount++;
		            neelmax=Math.max(neelmax,neelcount);
		        }
		        else{
		            neelcount=0;
		        }
		    }
		    if(tarmax>neelmax){
		        System.out.println("TARA");
		    }
		    else if(neelmax>tarmax){
		        System.out.println("NEEL");
		    }
		    else{
		        System.out.println("DRAW");
		    }
		}
	}
}

```

---

[View on CodeChef](https://www.codechef.com/problems/STRKCNT)