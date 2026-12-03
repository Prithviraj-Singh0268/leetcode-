class Solution {
    public boolean halvesAreAlike(String s) {
        String str = s.toLowerCase();
        
        int i = 0, j = str.length()/2, cnt1 = 0, cnt2 = 0;
        while(i<str.length()/2 && j<str.length()){
            char ch1 = str.charAt(i);
            char ch2 = str.charAt(j);
            if(isVowel(ch1)){
                cnt1++;
            }
            if(isVowel(ch2)){
                cnt2++;
            }
            i++;
            j++;
        }
        if(cnt1 == cnt2){
            return true;
        }
        return false;
    }
    public boolean isVowel(char c ){
        char [] vowels = {'a','e','i','o','u'};
        for(int i = 0; i < vowels.length; i++){
            if(vowels[i] == c){
                return true;
            }
        }
        return false;
    }
}