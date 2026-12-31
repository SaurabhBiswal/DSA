import java.util.*;
class Solution {
    public int shortestSubarray(int[] nums, int k) {
        int n=nums.length;
        long[] pref=new long[n+1];
        for(int i=0;i<n;i++){
            pref[i+1]=pref[i]+nums[i];
        }
        int minlength=n+1;
        Deque<Integer> dq=new ArrayDeque<>();
        for(int i=0;i<=n;i++){ 
           while(!dq.isEmpty()&&pref[i]-pref[dq.peekFirst()]>=k){
              minlength = Math.min(minlength,i-dq.pollFirst());
            }
            while(!dq.isEmpty()&&pref[i]<=pref[dq.peekLast()]){
                dq.pollLast();
            }
            dq.offerLast(i);
        }
        return minlength==n+1?-1:minlength;
    }
}