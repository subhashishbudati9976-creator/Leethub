class Solution {
    public int findNumbers(int[] nums) {
        /*//Aproach 1: Use count variable and increase it to do modulo 2 to find the answer
        int even=0;
        for(int i=0;i<nums.length;i++){
            int count=0;
            int n=nums[i];
            while(n!=0){
                n/=10;
                count++;
            }
            if(count%2==0){
                even++;
            }
        }
        return even;
        //Aproach 2: Convert num into string and find the length of the string and modulo 2
        int even=0;
        for(int i=0;i<nums.length;i++){
            String s = Integer.toString(nums[i]);
            int lenofs=s.length();
            if(lenofs%2==0){
                even++;
            }
        }
        return even;*/
        //Approach 3: Check ranges of even no of digits and modulo 2 method
        int even=0;
        for(int i=0;i<nums.length;i++){
            int n=nums[i];
            if((n>=10 && n<=99) || (n>=1000 && n<=9999) || (n==100000)){
                even++;
            }
        }
        return even;
    }
}