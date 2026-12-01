class Solution {
    public int longestMountain(int[] arr) {
        ArrayList<Integer>peak = new ArrayList<>();
        if(arr.length<3){
            return 0;
        }
        for(int i=1;i<arr.length-1;i++){
            if(arr[i]>arr[i+1] && arr[i]>arr[i-1]){
                peak.add(i);
            }
        }
        int maxlen=0;
        for(int i=0;i<peak.size();i++){
            int l =peak.get(i)-1;
            int r=peak.get(i)+1;
            while(l>0 && arr[l]>arr[l-1]){
                l--;
            }
            while(r<arr.length-1 && arr[r]>arr[r+1]){
                r++;
            }
            maxlen = Math.max(maxlen,r-l+1);
        }
        return maxlen;
    }
}