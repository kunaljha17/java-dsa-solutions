class Solution {
    public String removeKdigits(String num, int k) {
        StringBuilder ans = new StringBuilder();

        for(int i =0;i<num.length();i++){
            char digit = num.charAt(i);
            while(ans.length() >0 && k>0 && ans.charAt(ans.length()-1)>digit ){
                ans.deleteCharAt(ans.length()-1);
                k--;
            }
           ans.append(digit);
        }

        while(k>0){
            ans.deleteCharAt(ans.length()-1);
            k--;
        }
        int start = 0;
        while(start<ans.length() && ans.charAt(start)=='0'){
            start++;
        }
        if(start==ans.length()){
            return "0";
        }
        return ans.substring(start);
    }
}
