
import java.util.*;

class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        List<Integer>[] bucket = new List[nums.length + 1];

        Map<Integer, Integer> frequencyMap = new HashMap<>();

        // Step 1: Count frequency
        for (int n : nums) {
            frequencyMap.put(n, frequencyMap.getOrDefault(n, 0) + 1);
        }

        // Step 2: Place numbers into frequency buckets
        for (int key : frequencyMap.keySet()) {

            int frequency = frequencyMap.get(key);

            if (bucket[frequency] == null) {
                bucket[frequency] = new ArrayList<>();
            }

            bucket[frequency].add(key);
        }

        // Step 3: Collect top K elements
        int[] res = new int[k];
        int counter = 0;

        for (int pos = bucket.length - 1;
             pos >= 0 && counter < k; pos--) {

            if (bucket[pos] != null) {

                for (Integer integer : bucket[pos]) {
                    if (counter == k) {
                        break;
                    }

                    res[counter++] = integer;
                }
            }
        }

        return res;
    }
}
