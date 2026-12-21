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
