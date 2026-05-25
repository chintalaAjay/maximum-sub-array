class Solution {
    public String longestCommonPrefix(String[] strs) {
        if(strs.length==0 || strs==null) return "";
        String x=strs[0];
        
        for(int i=0;i<x.length();i++){
            char ch=x.charAt(i);

            for(int j=1;j<strs.length;j++){
                if(i==strs[j].length() || strs[j].charAt(i)!=ch){
                    return x.substring(0,i);
                }

            }

        }
        return x;
        
    }
}