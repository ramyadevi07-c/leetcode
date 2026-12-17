class Solution {
    public int compress(char[] chars) {
        int write =0;
        int i=0;
        while(i<chars.length){
            char currch = chars[i];
            int cnt = 0;
            while(i<chars.length && chars[i] == currch){
                i++;
                cnt++;
            }
            chars[write] = currch;
            write++;
            if(cnt>1){
                for(char c:String.valueOf(cnt).toCharArray()){
                    chars[write]=c;
                    write++;
                }
            }
        }
        return write;
    }
}