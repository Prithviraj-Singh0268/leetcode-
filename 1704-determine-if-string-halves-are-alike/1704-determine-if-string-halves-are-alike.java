class Solution {
    public boolean halvesAreAlike(String s) {
        int n = s.length();
        
        int i = 0, diff = 0;
        while(i<s.length()/2){
            char ch1 = s.charAt(i);
            char ch2 = s.charAt(i+ n/2);
            if(isVowel(ch1)){
                diff++;
            }
            if(isVowel(ch2)){
                diff--;
            }
            i++;
        }
        if(diff == 0){
            return true;
        }
        return false;
    }
    public boolean isVowel(char c ){
        switch(c){
            case 'a': case 'e': case 'i': case 'o': case 'u': case 'A': case 'E': case 'I': case 'O': case 'U': 
                return true;
            default: 
                return false;
        }
    }
}