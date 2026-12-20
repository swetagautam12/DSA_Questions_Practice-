class Solution {
    public int sumCounts(List<Integer> nums) {

        int sum_sqr = 0;
        int n = nums.size();
        for(int i=0;i<n;i++){
            boolean[] element = new boolean[101];
            int dist =0;
            for(int j=i;j<n;j++){
                if(!element[nums.get(j)])
                {dist++;
                element[nums.get(j)] = true;
                }

                sum_sqr += dist*dist;
            }
        }
        return sum_sqr;
    }
}