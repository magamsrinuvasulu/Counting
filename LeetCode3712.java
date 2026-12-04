class LeetCode3712{
    public int sumDivisibleByK(int[] nums, int k) {
        int[] count=new int[101];
        int sum=0;
        for(int i=0;i<nums.length;i++){
            count[nums[i]]++;
        }
        for(int i=1;i<=100;i++){
            if(count[i]>0&&count[i]%k==0){
                sum+=i*count[i];
            }
        }
        return sum;
    }
}