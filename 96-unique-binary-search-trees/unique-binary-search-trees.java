class Solution {
    public int numTrees(int n) {
        long catalant = 1;

        for(int i = 0; i < n; i++){
            catalant = catalant * 2 * (2*i + 1) / (i+2);
        }

        return (int)catalant;
    }
}