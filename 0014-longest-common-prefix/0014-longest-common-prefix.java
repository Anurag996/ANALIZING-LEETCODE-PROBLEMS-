class Solution {
    public String longestCommonPrefix(String[] strs) {
          if(strs ==null || strs.length==0){
            return "";
          }

          String fw= strs[0];

          for(int i=0;i<fw.length();i++){
            char ch = fw.charAt(i);
            for(int j=1;j<strs.length;j++ ){
                        if( i>= strs[j].length() || strs[j].charAt(i) != ch){
                            return fw.substring(0,i);
                        }                
            }
          }
          return fw ;
    }
}