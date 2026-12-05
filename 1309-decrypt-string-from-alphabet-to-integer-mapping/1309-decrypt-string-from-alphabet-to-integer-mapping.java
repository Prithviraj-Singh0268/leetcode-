class Solution {
    public String freqAlphabets(String s) {
        Map<String, String> h = Map.ofEntries(Map.entry("1", "a"),Map.entry("2", "b"),Map.entry("3", "c"),Map.entry("4", "d"),Map.entry("5", "e"), Map.entry("6", "f"),Map.entry("7", "g"), Map.entry("8", "h"), Map.entry("9", "i"),Map.entry("10#", "j"), Map.entry("11#", "k"), Map.entry("12#", "l"),Map.entry("13#", "m"), Map.entry("14#", "n"), Map.entry("15#", "o"),Map.entry("16#", "p"), Map.entry("17#", "q"), Map.entry("18#", "r"),Map.entry("19#", "s"), Map.entry("20#", "t"), Map.entry("21#", "u"),Map.entry("22#", "v"), Map.entry("23#", "w"), Map.entry("24#", "x"),Map.entry("25#", "y"), Map.entry("26#", "z"));
        StringBuilder sb = new StringBuilder("");
        int i = s.length(); 
        while(i>0){
            if(s.charAt(i-1) == '#'){
                String str = s.substring(i-3,i);
                sb.insert(0,h.get(str));
                i = i-3;
            }else{
                String str = s.substring(i-1,i);
                sb.insert(0,h.get(str));
                i--;
            }
        }
        return sb.toString();
    }
}