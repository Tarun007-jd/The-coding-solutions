class Solution {
    public List<Integer> findDuplicates(int[] arr) {
        ArrayList<Integer> al=new ArrayList<Integer>();
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]==arr[j]){
                    al.add(arr[i]);
                }
            }
        }
        return al;
    }
}