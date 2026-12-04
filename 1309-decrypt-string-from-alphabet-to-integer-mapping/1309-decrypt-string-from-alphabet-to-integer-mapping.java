class Solution {
    public static String freqAlphabets(String s) {
        boolean val = s.charAt(s.length()-1) == '#';
        StringBuilder sb = new StringBuilder("");
        String [] parts = s.split("#");
        int plen = parts.length;
        for(int i = 0; i < parts.length-1; i++){
            if(parts[i].length() == 2){
                String snippet = mapJtoZ(parts[i]);
                sb.append(snippet);
            }else{
                String snippet1 = mapAtoI(parts[i].substring(0,parts[i].length()-2));
                String snippet2 = snippet1 + mapJtoZ(parts[i].substring(parts[i].length()-2,parts[i].length()));
                sb.append(snippet2);
            }
        }
        if(val){
            String snippet1 = mapAtoI(parts[plen-1].substring(0,parts[plen-1].length()-2));
            String snippet2 = snippet1 + mapJtoZ(parts[plen-1].substring(parts[plen-1].length()-2,parts[plen-1].length()));
            sb.append(snippet2);
        }else{
            String snippet = mapAtoI(parts[plen-1]);
            sb.append(snippet);
        }
        return sb.toString();
    }
    public static String mapAtoI(String str){
        StringBuilder sb = new StringBuilder("");
        char [] ch = {'a','b','c','d','e','f','g','h','i'};
        for(int i = 0; i < str.length(); i++){
            int val = str.charAt(i) - '0';
            //System.out.println("val = " + val);
            sb.append(ch[val-1]);
        }
        return sb.toString();
    }
    public static String mapJtoZ(String str){
        StringBuilder sb = new StringBuilder("");
        char [] ch = {'j','k','l','m','n','o','p','q','r','s','t','u','v','w','x','y','z'};
        int val = Integer.parseInt(str);
        sb.append(ch[val-10]);
        return sb.toString();
    }

}