class Solution {
    public int maxScore(String s) {
        int l=1;
       
        int max=0;
        while(l<s.length()){
        int count0=0;
        int count1 =0;
            for(int i=0;i<l;i++){
                if(s.charAt(i)=='0'){
                count0++;
            }

            }
            for(int j=l;j<s.length();j++){
                if(s.charAt(j)=='1'){
                    count1++;
                }


            }
           int sum=count0+count1;
            max=Math.max(sum,max);
            l++;
        }
        return max;

    }
}