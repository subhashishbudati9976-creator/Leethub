class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        /*//Approach 1: Merge nums 2 with zeroes of nums1 and sort the array with inbuilt function
        for(int i=0;i<nums2.length;i++){
            nums1[m+i]=nums2[i];
        }
        Arrays.sort(nums1);
        //Approach2: Copy m elements of nums1 into temp array and compare nums2 and temp array for the lowest element and update nums1 new
        int tempnums1[]=new int[m];
        for(int i=0;i<m;i++){
            tempnums1[i]=nums1[i];
        }
        int p1=0;
        int p2=0;
        int p3=0;
        while(p1<m && p2<n){
        if(tempnums1[p1]<=nums2[p2]){
            nums1[p3]=tempnums1[p1];
            p1++;
        }else if(tempnums1[p1]>nums2[p2]){
            nums1[p3]=nums2[p2];
            p2++;
        }
            p3++;
        }
        while(p1<m){
            nums1[p3]=tempnums1[p1];
            p1++;
            p3++;
        }
        while(p2<n){
            nums1[p3]=nums2[p2];
            p2++;
            p3++;
        }
        */
        int p1=m-1;
        int p2=n-1;
        int p3=m+n-1;
        while(p1>=0 && p2>=0){
            if(nums2[p2]>nums1[p1]){
                nums1[p3]=nums2[p2];
                p2--;
            }
            else{
                nums1[p3]=nums1[p1];
                p1--;
            }
            p3--;
        }
        while(p1>=0){
            nums1[p3]=nums1[p1];
            p1--;
            p3--;
        }
        while(p2>=0){
            nums1[p3]=nums2[p2];
            p2--;
            p3--;
        }
    }
}