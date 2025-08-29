class Solution {
    public int aggressiveCows(int[] stalls, int k) {
        // code here
        Arrays.sort(stalls);
        int n = stalls.length;
        
        int low = 1;
        int high = stalls[n-1]-stalls[0];
        int ans = 0;
        
        while(low <= high){
            int mid = (low+high)/2;
            if(canPlace(stalls,k,mid)){
                low = mid +1;
                ans = mid;
            } else {
                high = mid-1;
            }
            
        }
        return ans;
    }
    
    public boolean canPlace(int[] stalls,int k ,int mid){
        int count = 1;
        int last = stalls[0];
        
        for(int i = 1;i<stalls.length;i++){
            if(stalls[i]-last >= mid){
                count++;
                last = stalls[i];
            }
            if(count >= k) return true;
        }
        return false;
        
    }
}                                                                                                                                                                                                           
