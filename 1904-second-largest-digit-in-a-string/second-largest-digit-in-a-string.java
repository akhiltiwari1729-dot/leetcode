class Solution {
    public int secondHighest(String s) {
        TreeSet<Integer> ls= new TreeSet<>();
        for(char i:s.toCharArray()){
            if(Character.isDigit(i)){
                ls.add(i -'0');
            }
        }
        return ls.size()<2? -1:ls.lower(ls.last());
    }
}