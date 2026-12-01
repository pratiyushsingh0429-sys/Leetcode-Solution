class Solution {
    public String restoreString(String s, int[] indices) {
        int n = s.length();
        char New [] = new char[n];
        for(int i =0;i<n;i++) {
            New[indices[i]] = s.charAt(i); 
        }

       return new String(New);
    }
}