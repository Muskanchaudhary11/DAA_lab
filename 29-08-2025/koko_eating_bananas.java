class Solution {
    public int minEatingSpeed(int[] piles, int h) {



        int high = Integer.MIN_VALUE;
        for(int i=0;i<piles.length;i++){
                 if(high < piles[i]){
                    high = piles[i];
                 }
        }
       
        int low =  1;
        while(low <= high){
            int mid = (low+high)/2;
            long hours = 0;
            for(int n : piles){
                hours += (n+mid-1)/mid;  
            }

            if(hours <= h){
                high = mid-1;
            } else {
                low = mid+1;
            }

        }
        return low; 


    }  
}
