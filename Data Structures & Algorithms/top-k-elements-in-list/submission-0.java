class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> countFre = new HashMap<>();
        for(int num : nums){
            countFre.put(num, countFre.getOrDefault(num, 0) + 1);
        }

        PriorityQueue<Integer> qp = new PriorityQueue(
            (a,b) -> countFre.get(b) - countFre.get(a)
        );

        qp.addAll(countFre.keySet());

        int[] result = new int[k];
        for(int i = 0; i < k; i++){
            result[i] = qp.poll();
        }

        return result;
    }
}
