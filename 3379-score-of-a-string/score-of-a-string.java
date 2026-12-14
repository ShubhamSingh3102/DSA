class Solution {
    public int scoreOfString(String s) {
        int[] asciiValues = s.chars().toArray();

        int sum = 0;
        for(int i = 1; i < asciiValues.length; i++){
            sum = sum + Math.abs(asciiValues[i-1] - asciiValues[i]);
        }
        return sum;
    }
}