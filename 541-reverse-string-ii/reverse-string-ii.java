
class Solution {
    public String reverseStr(String s, int k) {

        char[] ans = new char[s.length()];
        char[] arr = s.toCharArray();

        int index = 0;

        // Process every 2k characters
        for (int start = 0; start < arr.length; start += 2 * k) {

            // Find how many characters to reverse
            int size = Math.min(k, arr.length - start);

            char[] brr = new char[size];

            // Separate first k characters
            for (int i = 0; i < size; i++) {
                brr[i] = arr[start + i];
            }

            // Reverse stored elements
            int left = 0;
            int right = brr.length - 1;

            while (left < right) {
                char temp = brr[left];
                brr[left] = brr[right];
                brr[right] = temp;

                left++;
                right--;
            }

            // Put reversed elements into answer
            for (int j = 0; j < brr.length; j++) {
                ans[start + j] = brr[j];
            }

            // Copy next k characters without reversing
            for (int r = start + size;
                 r < Math.min(start + 2 * k, arr.length); r++) {

                ans[r] = arr[r];
            }
        }

        return new String(ans);
    }
}
