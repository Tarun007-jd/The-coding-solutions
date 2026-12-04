class Solution {
    public int moreFrequent(List<Integer> arr, int x, int y) {
        // code here
        int xc=0;
        int yc=0;
        for(int i=0;i<arr.size();i++){
            if(arr.get(i)==x){
                xc++;
            }
            if(arr.get(i)==y){
                yc++;
            }
        }
        if (xc > yc) {
                    return x;
                } else if (yc > xc) {
                    return y;
                } else {
                    return Math.min(x, y);
                }
    }
}