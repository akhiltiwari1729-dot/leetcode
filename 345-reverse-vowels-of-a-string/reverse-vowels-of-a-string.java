class Solution {
    public String reverseVowels(String s) {
        char[] arr = s.toCharArray();
        ArrayList<Character> list = new ArrayList<>();
        for (int i = 0; i < arr.length; i++) {
            if (arr[i]=='a' || arr[i]=='e' || arr[i]=='i' ||
                arr[i]=='o' || arr[i]=='u' || arr[i]=='A' ||
                arr[i]=='E' || arr[i]=='I' || arr[i]=='O' ||
                arr[i]=='U') {
                list.add(arr[i]);
            }
        }
        // Moved outside the first for loop
        int left = 0;
        int right = list.size() - 1;
        while (left < right) {
            char temp = list.get(left);
            list.set(left, list.get(right));
            list.set(right, temp);
            left++;
            right--;
        }
        int j = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i]=='a' || arr[i]=='e' || arr[i]=='i' ||
                arr[i]=='o' || arr[i]=='u' || arr[i]=='A' ||
                arr[i]=='E' || arr[i]=='I' || arr[i]=='O' ||
                arr[i]=='U') {
                arr[i] = list.get(j);
                j++;
            }
        }
        return new String(arr);
    }
}
