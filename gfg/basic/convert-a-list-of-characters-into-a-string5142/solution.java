class Solution {
    public String charToStr(String[] arr) {
        // code here
        StringBuilder ans=new StringBuilder();
        for(int i=0;i<arr.length;i++){
            ans.append(arr[i]);
        }
        return ans.toString();
    }
}