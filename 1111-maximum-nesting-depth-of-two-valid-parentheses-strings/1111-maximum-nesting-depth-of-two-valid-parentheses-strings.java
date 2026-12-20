class Solution {
    public int[] maxDepthAfterSplit(String seq) {
        int n = seq.length();
        int[] ans = new int[n];
        
        int countA = 0, countB =0; 
        for (int i=0; i<n; i++){
            char ch = seq.charAt(i);
            if (ch=='(') {
                if (countA==countB) {ans[i]=0; countA++;}
                else if (countA>countB) {ans[i]=1; countB++;}
            }  
            else {
                if (countB>0) {ans[i] = 1 ; countB--;} 
              else { ans[i] = 0; countA--;}
            } 
        }
        return ans;
    }
}