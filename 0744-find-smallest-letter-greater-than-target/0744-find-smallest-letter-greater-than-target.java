class Solution {
    public char nextGreatestLetter(char[] letters, char target) {
        int l = 0,h = letters.length - 1;
        char ans = letters[0];
        while(l <= h){
            int mid = l + (h - l)/2;
            if(letters[mid] - 'a' > target - 'a'){
                ans = letters[mid];
                h = mid - 1;
            }else {
                l = mid + 1;
            }
        } 
        return ans;
    }
}