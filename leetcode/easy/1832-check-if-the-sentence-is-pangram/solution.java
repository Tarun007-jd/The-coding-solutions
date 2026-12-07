class Solution {
    public boolean checkIfPangram(String s) {
        if(s.length()<26){
            return false;
        }
        var al=new ArrayList<Character>();
        for(char c: s.toCharArray()){
            al.add(c);
        }
        for(char a='a';a<='z';a++){
            if(!al.contains(a)){
                return false;
            }
        }
        return true;
    }
}