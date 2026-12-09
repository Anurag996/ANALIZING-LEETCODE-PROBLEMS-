class Solution {
    public String decryptMessage(String s) {

        String[] words = s.split(" ");
        StringBuilder  ans = new StringBuilder();

        for(int i=0; i<words.length;i++){
            int idx = words[i].lastIndexOf('#');

             String word = words[i].substring(0,idx);
            int key= Integer.parseInt(words[i].substring(idx+1))%26;

            for(int j=0;j< word.length(); j++){
                char ch = word.charAt(j);
                ch= (char)('a'+(ch-'a'-key+26)%26);
                ans.append(ch);
            }
            if(i<words.length-1){
                ans.append(" ");
            }
        }
        return ans.toString();
    }
}