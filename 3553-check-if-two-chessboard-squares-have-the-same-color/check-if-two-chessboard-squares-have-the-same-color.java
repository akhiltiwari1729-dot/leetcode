class Solution {
    public boolean checkTwoChessboards(String coordinate1, String coordinate2) {
        //coordinate 1
        char l1=coordinate1.charAt(0);
        char n1= coordinate1.charAt(1);
        //conerting to numbers 
        int c1=l1-'a'+1;
        int r1=n1-'0';
        int s1=c1+r1;
        int flag1=0;
        if(s1%2==0){
            flag1=1;
        }

        // coordinate 2;
        char l2=coordinate2.charAt(0);
        char n2= coordinate2.charAt(1);
        //conerting to numbers 
        int c2=l2-'a'+1;
        int r2=n2-'0';
        int s2=c2+r2;
        int flag2=0;
        if(s2%2==0){
            flag2=1;
        }
        if(flag1==flag2){
            return true;

        }
        return false;
    }
}