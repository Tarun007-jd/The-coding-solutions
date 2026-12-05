
class Solution {
    public boolean isArrayPresent(int a[], int b[]) {
        // code here
        HashMap<Integer,Integer> hp=new HashMap<>();
        for(int i=0;i<a.length;i++){
            hp.put(a[i],hp.getOrDefault(a[i],0)+1);
        }
        for(int i=0;i<b.length;i++){
            int count=hp.getOrDefault(b[i],0);
            if(count==0){
                return false;
            }
            hp.put(b[i],count-1);
        }
        return true;
    }
}
