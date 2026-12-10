class Solution {
    Boolean[][] dp;
    public boolean canCross(int[] stones) {
        int n = stones.length;
        if(stones[1] != 1){
            return false;
        }
        dp = new Boolean[n][n];
        return solve(stones, 1, 1);
    }
    public boolean solve(int[] stones, int position, int lastJump){
        if(position == stones.length - 1){
            return true;
        }
        // memoization
        if(dp[position][lastJump] != null){
            return dp[position][lastJump];
        }
        // length of jump
        for(int jump = lastJump - 1; jump <= lastJump +1; jump++){
            if(jump <= 0){
                continue;
            }
            int nextPosition = stones[position] + jump;
            for(int i = position + 1; i <stones.length; i++){
                if(stones[i] == nextPosition){
                    if(solve(stones, i, jump)){
                        return dp[position][lastJump] = true;
                    }

                }
            }
         }
        // return false;
        return dp[position][lastJump] = false;
    }
}