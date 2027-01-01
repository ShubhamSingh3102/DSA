class Solution {
    public List<List<Integer>> groupThePeople(int[] groupSizes) {
        List<List<Integer>> res = new ArrayList<>();
        HashMap<Integer, List<Integer>> map = new HashMap<>();

        for(int i = 0; i < groupSizes.length; i++){
            int size = groupSizes[i];
            
            // make group
            map.putIfAbsent(size, new ArrayList<>());

            List<Integer> currentGrp = map.get(size);
            currentGrp.add(i);
            
            if(currentGrp.size() == size){
                res.add(currentGrp);
                map.remove(size);
            }
        }
        return res;
    }
}