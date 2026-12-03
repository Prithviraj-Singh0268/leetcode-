class Solution {
    public boolean halvesAreAlike(String s) {
        String a = s.substring(0,s.length()/2);
        String b = s.substring(s.length()/2);
        Character [] vowels = {'a','e','i','o','u','A','E','I','O','U'};
        List<Character> l = Arrays.asList(vowels);
        int i = 0, j = 0, cnt1 = 0, cnt2 = 0;
        while(i<a.length() && j<b.length()){
            char ch1 = a.charAt(i);
            char ch2 = b.charAt(j);
            if(l.contains(ch1)){
                cnt1++;
            }
            if(l.contains(ch2)){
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
}