class Solution {
    public int[] sortArrayByParity(int[] nums) {
        ArrayList<Integer>el=new ArrayList<>();
        ArrayList<Integer>ol= new ArrayList<>();
        int [] ans = new int [nums.length];
        for(int i=0;i<nums.length;i++){
            if(nums[i]%2==0){
                el.add(nums[i]);
            }
            else{
                ol.add(nums[i]);
            }
        }
       
       for(int j=0;j<el.size();j++){
        ans[j]=el.get(j);
       }
       for(int r=0;r<ol.size();r++){
        ans[el.size()+r]=ol.get(r);

       }
       return ans;
    }
}