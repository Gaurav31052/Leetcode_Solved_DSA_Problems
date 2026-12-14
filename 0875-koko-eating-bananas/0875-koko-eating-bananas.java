class Solution {
public static int findMax(int[] piles){
    int max=Integer.MIN_VALUE;
    for(int i=0;i<piles.length ; i++){
        if(piles[i]>max){
            max=piles[i];
        }
    }
    return max;
}

public static int timeRequired(int[] piles, int n){
    int time=0;
    for(int i=0;i<piles.length;i++){
        time+=Math.ceil((double)piles[i] / (double)n);
    }
    return time;
}

    public int minEatingSpeed(int[] piles, int h) {
        int low=1;
        int high =findMax(piles);
        while(low<=high){
            int mid =(low+high)/2;
            int time =timeRequired(piles,mid);
            if(time<=h){
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return low;
    }
}