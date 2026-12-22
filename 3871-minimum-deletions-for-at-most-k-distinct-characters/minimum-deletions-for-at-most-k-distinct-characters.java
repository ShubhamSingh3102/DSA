class Solution {
    public int minDeletion(String s, int k) {
        char[] str = s.toCharArray();

        HashMap<Character, Integer> map = new HashMap<>();

        for(int i = 0; i < str.length; i++){
            map.put(str[i], map.getOrDefault(str[i], 0) + 1);
        }


        if(map.size() <= k){
            return 0;
        }

        int count = 0;

        while(map.size() > k){
            char minChar = ' ';
            int minFreq = Integer.MAX_VALUE;

            for(Map.Entry<Character, Integer> entry: map.entrySet()){
                if(entry.getValue() < minFreq){
                minFreq = entry.getValue();
                minChar = entry.getKey();
                }
            }

            count += minFreq;
            map.remove(minChar);
        }
        return count;
    }
}