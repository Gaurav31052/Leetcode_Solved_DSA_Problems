class Solution {
    public long totalCost(int[] costs, int k, int candidates) {
        long sum=0;
         PriorityQueue<Integer> left = new PriorityQueue<>();
         PriorityQueue<Integer> right = new PriorityQueue<>();

        int hired = 0;
        int i=0;
        int j = costs.length-1;

        while(hired<k){
            while(left.size()<candidates && i<=j){
                left.offer(costs[i]);
                i++;
            }
            
            while(right.size()<candidates && i<=j){
                right.offer(costs[j]);
                j--;
            }

            int minleft = left.size()>0?left.peek():Integer.MAX_VALUE;
            int minright = right.size()>0?right.peek():Integer.MAX_VALUE;

            if(minleft<=minright){
                sum+=left.poll();
            }
            else{
                sum+=right.poll();
            }

            hired++;
            
        }
       return sum;
    }
}