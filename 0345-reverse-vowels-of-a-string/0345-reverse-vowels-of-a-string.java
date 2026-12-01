class Solution {
    public String reverseVowels(String s) {
        int left =0;
        int right = s.length()-1;
        char [] arr =s.toCharArray();
        while(left<right){
            while(left<right && !isvowel(arr[left])){
                left++;
            }
            while(left<right && !isvowel(arr[right])){
                right--;
            }
            if(left<right){
                char temp = arr[left];
                arr[left]=arr[right];
                arr[right]=temp;
                left++;
                right--;
            }
        }
        return new String(arr);
    }
    public boolean isvowel(char v){
        if(v=='a'||v=='e'||v=='i'||v=='o'||v=='u'||v=='A'||v=='E'||v=='I'||v=='O'||v=='U'){
            return true;
        }
        return false;
    }
}