class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String,Integer> fre=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            String str=arr[i];
            fre.put(str,fre.getOrDefault(str,0)+1);
        }
        for(int i=0;i<arr.length;i++){
            String str=arr[i];
            if(fre.get(str)==1){
                k--;
                if(k==0){
                    return str;
                }
            }
        }
        return "";
    }
}