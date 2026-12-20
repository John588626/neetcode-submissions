class Solution {
    public int[] twoSum(int[] nums, int target) {
       //Map<Integer, Integer> numMap = IntStream.range(0, nums.length)
       // .boxed()
        //.collect(Collectors.toMap(
          //  i -> i,          // Key: index
          //  i -> nums[i],    // Value: element
          // (a, b) -> b,     // Merge function (if duplicate keys occur)
          //  HashMap::new     // Explicitly return a HashMap
        //)); 

        //for(int i=0;i<nums.length;i++){
           // int goal = target-nums[i];
           // if(numMap.containsValue(goal) && goal!=nums[i]){
             //   System.out.println([,]);
           // }
        //}
        
        Map<Integer, Integer> seen = new HashMap<>();
    for (int i = 0; i < nums.length; i++) {
     int diff = target - nums[i];
        if (seen.containsKey(diff)) {
            return new int[]{seen.get(diff), i};
    }
    seen.put(nums[i], i);
    }
    return new int[]{};
    }
}
