class Solution {
    public int numUniqueEmails(String[] emails) {
        Set<String> set = new HashSet<>();
        for(String email:emails){
            int index=email.indexOf("@");
            String str1 = email.substring(0,index);
            String str2 = email.substring(index);
            int plusindex = str1.indexOf('+');
            String str3=str1;
            if(plusindex!=-1){
                str3 = str1.substring(0,plusindex);
            }
            str3=str3.replace(".","");
            set.add(str3+str2);
        }
        return set.size();
    }
}