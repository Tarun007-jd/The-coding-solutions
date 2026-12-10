class Solution {
    public int fib(int n){
        if(n==0 || n==1){
            return n;
        }
        return fib(n-1)+fib(n-2);
    }
    public ArrayList<Integer> fibonacciNumbers(int n) {
        ArrayList<Integer> al=new ArrayList();
        for(int i=0;i<n;i++){
            al.add(fib(i));
        }
        return al;
    }
}