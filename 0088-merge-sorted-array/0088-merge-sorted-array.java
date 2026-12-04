class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        //Approach 1: Merge nums 2 with zeroes of nums1 and sort the array with inbuilt function
        for(int i=0;i<nums2.length;i++){
            nums1[m+i]=nums2[i];
        }
        Arrays.sort(nums1);
    }
}