class Solution {
    public int firstMatchingIndex(String s) {
        char arr[] = s.toCharArray();
        int n  = arr.length;
        for(int i = 0;i < n/2 + 1;i ++){
            if(arr[i] == arr[n - 1 - i]){
                return i;
            }
        }
        return -1;
    }
}