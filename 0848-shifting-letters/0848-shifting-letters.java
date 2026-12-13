
class Solution {
    public String shiftingLetters(String s, int[] shifts) {
        char[] arr = s.toCharArray();
        int pos = 0;

        for(int i = shifts.length - 1; i >= 0; i--) {
            pos = (pos + shifts[i]) % 26;

            arr[i] = (char)('a' + (arr[i] - 'a' + pos) % 26);
        }

        return new String(arr);
    }
}
