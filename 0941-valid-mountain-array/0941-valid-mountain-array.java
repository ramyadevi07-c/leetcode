class Solution {
    public boolean validMountainArray(int[] arr) {
        int n = arr.length;
        if (n < 3) {
            return false;
        }
        int l = 0;
        while(l<n-1 && arr[l]<arr[l+1]){
            l++;
        }
        int r=n-1;
        while(r>0 && arr[r]<arr[r-1]){
            r--;
        }
        return l==r && l!=0 && r!=n-1;

    }
}
