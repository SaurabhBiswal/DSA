import java.util.*;
class Solution {
    public int reversePairs(int[] nums) {
        return mergesort(nums,0,nums.length-1);
    }
    private int mergesort(int[] nums,int left,int right){
        if(left>=right){
            return 0;
        }
        int mid=left+(right-left)/2;
        int count=0;
        count+=mergesort(nums,left,mid);
        count+=mergesort(nums,mid+1,right);
        count+=countpairs(nums,left,mid,right);
        merge(nums,left,mid,right);
        return count;
    }
    private int countpairs(int[] nums,int left,int mid,int right){
        int count = 0;
        int j=mid+1;
        for(int i=left;i<=mid;i++){
            while(j<=right&&(long)nums[i]>2L*nums[j]){
                j++;
            }
            count+=(j-(mid+1));
        }
        return count;
    }
    private void merge(int[] nums,int left,int mid,int right){
        int [] temp=new int[right-left+1];
        int p1=left,p2=mid+1,idx=0;
        while(p1<=mid&&p2<=right){
            if(nums[p1]<=nums[p2]){
                temp[idx++]=nums[p1++];
            }else{
                temp[idx++]=nums[p2++];
            }
        }
        while(p1<=mid){
            temp[idx++]=nums[p1++];
        }
        while(p2<=right){
            temp[idx++]=nums[p2++];
        }
        for(int i=0;i<temp.length;i++){
            nums[left+i]=temp[i];
        }
    }
}