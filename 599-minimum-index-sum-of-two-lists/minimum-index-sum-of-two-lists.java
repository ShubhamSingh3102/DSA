class Solution {
    public String[] findRestaurant(String[] list1, String[] list2) {
        HashMap<String,Integer> list1map = new HashMap<>();
        HashMap<String,Integer> ans = new HashMap<>();

        for(int i = 0; i < list1.length; i++){
            list1map.putIfAbsent(list1[i], i);
        }


        for(int i = 0; i < list2.length; i++){
            if(list1map.containsKey(list2[i])){
                ans.put(list2[i], (list1map.get(list2[i]) + i));
            }
        }

        int minValue = Integer.MAX_VALUE;
        String minString = " ";
        ArrayList<String> resultList = new ArrayList<>();
    
        for(Map.Entry<String, Integer> entry: ans.entrySet()){
            if(entry.getValue() < minValue){
                minValue = entry.getValue();
                // uske better mil jaata h to clear
                resultList.clear();
                minString = entry.getKey();
                resultList.add(minString);
            }else if(entry.getValue() == minValue){
                minString = entry.getKey();
                resultList.add(minString);
            }
        }
        return resultList.toArray(new String[0]);
    }
}