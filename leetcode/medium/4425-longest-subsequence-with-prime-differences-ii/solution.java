import java.math.BigInteger;
class Solution {
    public int longestGoodSubsequence(int[] nums) {
        int [] zan=nums;
        int len=zan.length,best=1,max=0;;
        for(int v:zan) if(v>max) max=v;
        BitSet comp=new BitSet(max+1);
        for(int i=2;i*i<=max;i++){
            if(!comp.get(i)){
                for(int j=i*i;j<=max;j+=i) comp.set(j);
            }
        }
        int [] mem=new int[len];
        Arrays.fill(mem,1);
        for(int curr=1;curr<len;curr++){
            for(int prev=0;prev<curr;prev++){
                int diff=Math.abs(zan[curr]-zan[prev]);
                if(diff>1 && !comp.get(diff)){
                    mem[curr]=Math.max(mem[curr],mem[prev]+1);
                }
            }
            best=Math.max(best,mem[curr]);
        }
        return best;
    }
}