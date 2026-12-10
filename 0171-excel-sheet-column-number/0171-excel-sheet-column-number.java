class Solution {
    public int titleToNumber(String columnTitle) {
        int columnval = 0;
        for(int i=0;i<columnTitle.length();i++){
            int val = (columnTitle.charAt(i)-'A')+1;
            columnval = columnval*26 + val;
        }
        return columnval;
    }
}