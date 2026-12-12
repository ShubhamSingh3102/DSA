class Solution {
    public int maximumProduct(int[] nums) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());

        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        for (int i = 0; i < nums.length; i++) {
            maxHeap.add(nums[i]);
            minHeap.add(nums[i]);
        }

        int largest = maxHeap.peek();

        // max nikalo
        int product1 = 1;
        for (int i = 0; i < 3; i++) {
            product1 = product1 * maxHeap.poll();
        }

        // top 2 min nikalo
        int product2 = 1;
        for (int i = 0; i < 2; i++) {
            product2 = product2 * minHeap.poll();
        }

        // and 1 largest se multiply kr do
        product2 = product2 * largest;

        return Math.max(product1, product2);
    }
}