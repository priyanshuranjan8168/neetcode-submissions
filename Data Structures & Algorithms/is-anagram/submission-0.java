class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()) return false;
       char[] s1=new char[26];
       for(int i=0;i<s.length();i++){
         s1[s.charAt(i)-'a']++;
       }
       for(int i=0;i<t.length();i++){
        s1[t.charAt(i)-'a']--;
       }
       for(int i=0;i<26;i++){
        if(s1[i]!=0) return false;
       }
       return true;
    }
}
