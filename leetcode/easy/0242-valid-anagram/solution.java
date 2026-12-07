class Solution {
    public boolean isAnagram(String s, String t) {
        char[] n=new char[s.length()];
        for(int i=0;i<n.length;i++){
            n[i]=s.charAt(i);
        }
        char[] m=new char[t.length()];
        for(int i=0;i<m.length;i++){
            m[i]=t.charAt(i);
        }
        if(s.length()!=t.length()){
            return false;
        }
        Arrays.sort(n);
        Arrays.sort(m);
        for(int i=0;i<n.length;i++){
            if(n[i]!=m[i]){
                return false;
            }
        }
    return true;

        // int sum=0;
        // for(int i=0;i<s.length();i++){
        //     sum+=s.charAt(i);
        // }
        // for(int i=0;i<t.length();i++){
        //     sum-=t.charAt(i);
        // }
        // if(sum==0){
        //     return true;
        // }
        // else{
        //     return false;
        // }
    }
}