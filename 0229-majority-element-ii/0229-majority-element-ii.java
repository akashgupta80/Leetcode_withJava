class Solution {
    public List<Integer> majorityElement(int[] nums) {

        List<Integer> result = new ArrayList<>();
        HashMap<Integer, Integer> map = new HashMap<>();
        int n = nums.length;
        int limit = n /3;
        
        for(int i = 0; i < n; i++){
            map.put(nums[i], map.getOrDefault(nums[i], 0) +1);
        }
        for(int key : map.keySet()){
            if(map.get(key) > limit){
                result.add(key);
            }
        }
         return result;
    }
}