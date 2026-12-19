class Solution {
    public int lengthOfLastWord(String s) {
       
        int count = 0;
        boolean check = true;
        for(int i = s.length() - 1 ; i >= 0  ; i-- ){
            if(s.charAt(i)!= ' '){
                count++;
                check = false;
            }
            else if (!check){
                break;
            }
        }
        return count;
    }
}