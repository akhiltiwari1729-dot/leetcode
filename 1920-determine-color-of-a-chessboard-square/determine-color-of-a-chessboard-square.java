class Solution {
    public boolean squareIsWhite(String coordinates) {
        char letter =coordinates.charAt(0);
        char number = coordinates.charAt(1);
       // conerting into numbers 
       int col= letter-'a'+1;
       int row= number-'0';
       int sum=col+row;
       //even sum==black&& odd sum==white
       if(sum%2==0){
        return false;
       }
       return true;
    }
}