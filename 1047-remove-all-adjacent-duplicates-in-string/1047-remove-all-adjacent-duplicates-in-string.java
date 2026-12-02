class Solution {
    public String removeDuplicates(String s) {
        Stack<Character>stk = new Stack<>();
        char[]ch = s.toCharArray();
        for(char c:ch){
            if(stk.isEmpty()){
                stk.push(c);
            }
            else if(!stk.isEmpty()){
                if(c==stk.peek()){
                    stk.pop();
                }
                else{
                    stk.push(c);
                }
            }
        }
                
        StringBuilder sb = new StringBuilder();
        for(char c:stk){
            sb.append(c);
        }
        return sb.toString();
    }
}
