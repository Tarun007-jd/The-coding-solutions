class Solution {
    public int candyDistribution(int numAdults, int numChildren) {
        int adults=numAdults;
        int children=numChildren+1;
        int time=0;
        while(true){
            int acandy=4;
            int ccandy=8;
            if(adults<4){
                ccandy+=(4-adults);
            }
            if(children<8){
                acandy+=(8-children);
            }
            int adultsser=Math.min(adults,acandy);
            int childser=Math.min(children,ccandy);
            if(childser==children){
                return time;
            }
            adults-=adultsser;
            children-=childser;
            time+=5;
        }
    }
}