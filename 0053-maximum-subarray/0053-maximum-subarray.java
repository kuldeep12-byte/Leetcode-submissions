class Solution {
    public int maxSubArray(int[] nums) {
        int sum=0;
        int n=nums.length;
        int maxim=Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            sum=sum+nums[i];
            maxim=Math.max(maxim,sum);

            if(sum<0){
                sum=0;
            }
        }return maxim;
        }
        
    }
