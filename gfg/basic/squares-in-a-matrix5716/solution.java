class Solution {
    public int squaresInMatrix(int m, int n) {
        // code here
        int sum=0;
        while(n>0 && m>0){
            sum+=n*m;
            n--;
            m--;
        }
        return sum;
    }
};
