# LIGHTSOUT

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Lights Out

The lights on the spaceship are out! The ship has $N$ rooms connected by $N - 1$ corridors, so that every room can be reached from every other room.

Two crewmates are standing in different rooms: Crewmate 1 in room $A$ and Crewmate 2 in room $B$. They want to swap rooms, so Crewmate 1 must end up in room $B$ and Crewmate 2 in room $A$.

Every second, each crewmate either stays where they are or walks along one corridor to an adjacent room. Both crewmates choose independently, and both moves happen at the same time.

Since they can't see in the dark:

- they must never be in the same room at the end of a second, and
- they must never walk along the same corridor in opposite directions during the same second.

A crewmate may walk into the room that the other crewmate is leaving during that same second.

Find the minimum number of seconds the crewmates need to swap rooms, or report $-1$ if it is impossible.

### Input Format
- The first line of input will contain a single integer $T$, denoting the number of test cases.
- Each test case consists of multiple lines of input. The first line of each test case contains three space-separated integers $N$, $A$ and $B$ — the number of rooms and the starting rooms of Crewmate 1 and Crewmate 2. The next $N - 1$ lines each contain two space-separated integers $u$ and $v$, denoting a corridor between rooms $u$ and $v$.
### Output Format

For each test case, output on a new line the minimum number of seconds needed for the crewmates to swap rooms, or $-1$ if it is impossible.

### Constraints
- $1 \leq T \leq 10^4$
- $2 \leq N \leq 2 \cdot 10^5$
- $1 \leq A, B \leq N$ and $A \neq B$
- $1 \leq u, v \leq N$
- Every room can be reached from every other room using the corridors.
- The sum of $N$ over all test cases does not exceed $2 \cdot 10^5$.
### Sample 1:
Input
Output

```
4
3 1 3
1 2
2 3
4 2 3
1 2
1 3
4 1
7 1 6
1 2
2 3
3 4
4 5
5 6
2 7
6 4 1
1 4
1 2
2 3
2 5
6 2

```

```
-1
4
9
5

```

### Explanation:

 **Test case 1:**  It can be shown that the crewmates cannot swap rooms.

 **Test case 2:**  One optimal plan, listing the rooms of Crewmate 1 and Crewmate 2 at the end of each second:

- Second $1$: rooms $1$ and $3$.
- Second $2$: rooms $4$ and $1$.
- Second $3$: rooms $1$ and $2$.
- Second $4$: rooms $3$ and $2$.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-02T15:41:42.080Z  

```java
import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here

	}
}

```

---

[View on CodeChef](https://www.codechef.com/problems/LIGHTSOUT)