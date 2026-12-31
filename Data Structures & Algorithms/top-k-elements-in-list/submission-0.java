class Solution {
    public int[] topKFrequent(int[] nums, int k) {
         HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if (map.get(nums[i]) == null) {
                map.put(nums[i], 1);
            } else {
                map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
            }
        }

        List<Map.Entry<Integer, Integer>> list = new ArrayList<>(map.entrySet());

        list.sort(Map.Entry.comparingByValue(Comparator.reverseOrder()));

        int ans[] = new int[k];
        int i = 0;

        for (Map.Entry<Integer, Integer> entry : list) {
            if (i == k) {
                break;
            }
            System.out.println("Key: " + entry.getKey() + ", Value: " + entry.getValue());
            ans[i] = entry.getKey();
            i++;
        }
        return ans;
    }
}
