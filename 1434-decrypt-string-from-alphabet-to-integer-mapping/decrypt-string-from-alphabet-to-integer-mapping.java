class Solution {
    public String freqAlphabets(String s) {
        StringBuilder s1=new StringBuilder();
        for(int i=0;i<s.length();i++){
            if(i+2<s.length()&&s.charAt(i+2)=='#'){
                int num=(s.charAt(i)-'0')*10+(s.charAt(i+1)-'0');
                s1.append((char)(num+'a'-1));
                i+=2;
            }
            else{
                s1.append((char)(s.charAt(i)-'0'+'a'-1));
            }
        }
        return s1.toString();
    }
}