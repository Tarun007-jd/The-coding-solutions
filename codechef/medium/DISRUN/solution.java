import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		Scanner sc=new Scanner(System.in);
    int x=sc.nextInt();
    int y=sc.nextInt();
    int t=sc.nextInt();
    int d=sc.nextInt();
    int po=t*x;
    int bu=d+(y*t);
    if(po>=bu){
        System.out.println("YES");
    }
    else{
        System.out.println("NO");
    }
	}
}
