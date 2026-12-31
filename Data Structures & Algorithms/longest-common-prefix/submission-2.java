class Solution {
    public String longestCommonPrefix(String[] strs) {
        String str="";
        int min=strs[0].length();
        for(int i=0;i<strs.length;i++){
            if(strs[i].length()<=min){
                min=strs[i].length();
                str=strs[i];
            }
        }
        int break1=0;
        boolean flag=false;
       for(int i=0;i<min;i++){
        for(int j=0;j<strs.length;j++){
            if(str.charAt(i)!=strs[j].charAt(i)) {
             break1=i;
             flag=true;
             break;
            }
        }
        if(flag) break;
       }
       if(!flag) return str;
       return str.substring(0,break1);
    }
}