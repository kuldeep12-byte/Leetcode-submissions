class Solution {

    static int findPivotindex(int[] nums){
        int s=0;
        int n=nums.length;
        int e=nums.length-1;
        int ans=-1;
        if(nums[s]<=nums[e]){
            return -1;
        }
        while(s<=e){
            int mid=s+(e-s)/2;
            if(nums[mid]<=nums[n-1]){
                e=mid-1;

            }else if(nums[mid]>nums[n-1]){
                ans=mid;
                s=mid+1;
            }
        }return ans;
    }
    static int binarySearch(int[] nums,int s ,int e, int target){
        
        while(s<=e){
            int mid=s+(e-s)/2;
            if(nums[mid]==target){
                return mid;
            }else if(target>nums[mid]){
                s=mid+1;
            }else{
                e=mid-1;
            }
        }return -1;
    }

    
    public int search(int[] nums, int target) {
        int n=nums.length;
        int pivotIndex=findPivotindex(nums);
        if (pivotIndex==-1){
            int ans=binarySearch(nums,0,n-1,target);
            return ans;
        }else{
            int startarray1=0;
            int endarray1=pivotIndex;
            int startarray2=pivotIndex+1;
            int endarray2=nums.length-1;
            if(target>=nums[startarray1] && target<=nums[endarray1]){
                int ans=binarySearch(nums,startarray1,endarray1,target);
                return ans;
            }



            
            if(target>=nums[startarray2] && target<=nums[endarray2]){
                int ans=binarySearch(nums,startarray2,endarray2,target);
                return ans;
            }

        }return -1;

    
    }
}