class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        
        //hashMap
        HashMap<Integer, Integer>map = new HashMap<>();

        for(int i=0; i<n; i++){
            map.put(nums[i], i);
        }

        for(int[] pos : operations){
            int x = pos[0],
                y = pos[1];

            int index = map.get(x);
            nums[index] = y;

            map.remove(x);
            map.put(y, index);

        }

        return nums;

    }
}