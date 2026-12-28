class Solution {
    public List<String> cellsInRange(String s) {
        ArrayList<String>ans= new ArrayList<>();
         char startCol=s.charAt(0);
         char endCol=s.charAt(3);
         char startRow=s.charAt(1);
         char endRow=s.charAt(4);
        for(char i=startCol;i<=endCol;i++){
            for(char j= startRow;j<=endRow;j++){
             ans.add(i+""+j);
            }
            
        }
        return ans;
    }
}