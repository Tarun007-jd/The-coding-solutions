import java.util.*;

class Solution {
    public ArrayList<Integer> elementsLessThanK(int[] arr, int k) {
        // code here
        var al=new ArrayList<Integer>();
        for(int i=0;i<arr.length;i++){
            if(arr[i]<k){
                al.add(arr[i]);
            }
        }
        return al;
    }
}