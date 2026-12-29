class Solution {
    public int bulbSwitch(int n) {
        // if(n==0){
        //     return 0;
        // }
        // boolean [] arr = new boolean[n];
        // for(int i=1;i<=n;i++){
        //     for(int j=i-1;j<n;j+=i){
        //         arr[j] = !arr[j];
        //     }
        // }
        // int cnt =0;
        // for(boolean t : arr){
        //     if(t){
        //         cnt++;
        //     }
        // }
        // return cnt;
        return (int)Math.sqrt(n);
    }
}