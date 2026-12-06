class MinDistinctFreqPair{
    public int[] minDistinctFreqPair(int[] nums) {
        int[] freq=new int[101];
        for(int i=0;i<nums.length;i++){
            freq[nums[i]]++;
        }
        for(int i=0;i<=100;i++){
            for(int j=i+1;j<=100;j++){
                if(freq[i]>0&&freq[j]>0&&freq[i]!=freq[j]){
                    return new int[]{i,j};
                }
            }
        }
        return new int[]{-1,-1};
    }
}