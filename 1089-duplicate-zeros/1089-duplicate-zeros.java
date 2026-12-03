class Solution {
    public void duplicateZeros(int[] arr) {
        /*
        //Approach1: Where there is zero shift all elements to the right and place a zero at I+1 with fixed length
        int n=arr.length;
        for(int i=0;i<n;i++){
            if(arr[i]==0 && i+1<n){
                for(int j=n-1;j>i+1;j--){
                    arr[j]=arr[j-1];
                }
                arr[i+1]=0;
                i++;
            }
        }*/
        int n = arr.length;
        int count = 0;
        for (int x : arr) {
            if (x == 0) count++;
        }

        for (int i = n - 1, j = n + count - 1; i >= 0; i--, j--) {
            if (j < n) {
                arr[j] = arr[i];
            }
            if (arr[i] == 0) {
                j--;
                if (j < n) {
                    arr[j] = 0;
                }
            }
        }
    }
}