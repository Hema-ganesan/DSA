class Solution {
    public char nextGreatestLetter(char[] letters, char target) {
        int a=target-'a';
        Arrays.sort(letters);
        for(int i=0;i<letters.length;i++){
            int b=letters[i]-'a';
            if(b>a){
                return (char)(b+'a');
            }
        }
        return letters[0];
    }
}