class Solution {

    public String encode(List<String> strs) {
        StringBuilder str = new StringBuilder();
        for(String s : strs){
            str.append(s.length()).append('#').append(s);
        }
        return str.toString();
    }

    public List<String> decode(String str) {
        List<String> strs = new ArrayList<>();
        int i = 0;
        while(i < str.length()){
            int length = 0;
            while(str.charAt(i) != '#'){
                length = length * 10 + (str.charAt(i) - '0');
                i++;
            }
            i++;
            String s = str.substring(i, i + length);
            strs.add(s);

            i += length;
        }
        return strs;
    }
}
