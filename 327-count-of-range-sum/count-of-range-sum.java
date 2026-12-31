import java.util.*;
class Solution {
    public int countRangeSum(int[] nums, int lower, int upper) {
        int n=nums.length;
        long[] prefix=new long[n+1];
        for(int i=0;i<n;i++){
            prefix[i+1]=prefix[i]+nums[i];
        }
        return mergesort(prefix,0,n,lower,upper);
    }
    private int mergesort(long[] prefix,int left,int right,int lower,int upper){
        if(left>=right){
            return 0;
        }
        int mid=left+(right-left)/2;
        int count=0;
        count+=mergesort(prefix,left,mid,lower,upper);
        count+=mergesort(prefix,mid+1,right,lower,upper);
        count+=countpairs(prefix,left,mid,right,lower,upper);
        merge(prefix,left,mid,right);
        return count;
    }
    private int countpairs(long[] prefix,int left,int mid,int right,int lower,int upper){
        int count =0;
        int k=mid+1;
        int j=mid+1;
        for(int i=left;i<=mid;i++){
            while(k<=right&&prefix[k]-prefix[i]<lower){
                k++;
            }
            while(j<=right&&prefix[j]-prefix[i]<=upper){
                j++;
            }
            count+=(j-k);
        }
        return count;
    }
    private void merge(long[] prefix,int left,int mid,int right){
        long[] temp=new long[right-left+1];
        int p1=left,p2=mid+1,idx=0;
        while(p1<=mid&&p2<=right){
            if(prefix[p1]<prefix[p2]){
                temp[idx++]=prefix[p1++];
            }else{
                temp[idx++]=prefix[p2++];
            }
        }
        while(p1<=mid){
            temp[idx++]=prefix[p1++];
        }
        while(p2<=right){
            temp[idx++]=prefix[p2++];
        }
        for(int i=0;i<temp.length;i++){
            prefix[left+i]=temp[i];
        }
    }
}