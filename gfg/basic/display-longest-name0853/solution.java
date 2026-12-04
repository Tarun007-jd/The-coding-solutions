class Solution {
    public String longest(String[] arr) {
        // code here
        String max="";
        for(int i=0;i<arr.length;i++){
            String str=arr[i];
            if(str.length()>max.length()){
                max=str;
            }
        }
        return max;
    }
}