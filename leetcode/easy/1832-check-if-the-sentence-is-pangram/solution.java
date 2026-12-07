class Solution {
    public boolean checkIfPangram(String s) {
        boolean[] seen=new boolean[26];
        for(char c: s.toCharArray()){
            seen[c - 'a'] = true;
        }
        for(boolean b : seen){
            if(!b){
                return false;
            }
        }
        return true;
        
        
        // if(s.length()<26){
        //     return false;
        // }
        // var al=new ArrayList<Character>();
        // for(char c: s.toCharArray()){
        //     al.add(c);
        // }
        // for(char a='a';a<='z';a++){
        //     if(!al.contains(a)){
        //         return false;
        //     }
        // }
        // return true;
    }
}