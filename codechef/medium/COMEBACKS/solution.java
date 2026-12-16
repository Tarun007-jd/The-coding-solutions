import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		while(n-->0){
		    int a=sc.nextInt();
		    int [] arr=new int[a];
		    for(int i=0;i<a;i++){
		        arr[i]=sc.nextInt();
		    }
		    boolean[] id =new boolean[101];
		    id[arr[0]]=true;
		    int count=0;
		    for(int i=1;i<a;i++){
		        if(arr[i]!=arr[i-1] && id[arr[i]]){
		            count++;
		        }
		        id[arr[i]]=true;
		    }
		    System.out.println(count);
		}
	}
}
