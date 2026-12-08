class Solution {
    public String longestCommonPrefix(String[] strs) {
        String s=strs[0];
        String v=strs[0];
        String b;
        for(int i=0;i<strs.length;i++){
            b=strs[i];
            s="";
            for(int j=0;j<b.length()&&j<v.length();j++){
                if(v.charAt(j)==b.charAt(j)){
                    s+=v.charAt(j);
                }
                else{
                    break;
                }
            }
            v=s;
        }
        return s;
    }
}