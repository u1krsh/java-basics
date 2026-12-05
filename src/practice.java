import java.util.*;

public class practice {
    public static void main(String[] args) {
        int[] nums = new int[]{1, 1, 1, 2, 2, 3};
        int k = 2;
        HashMap<Integer, Integer> hm = new HashMap<>();
        for(int x : nums) hm.merge(x, 1, Integer::sum);

        PriorityQueue<int[]> heap = new PriorityQueue<>((a,b) -> b[1]-a[1]);

        for(Map.Entry<Integer, Integer> e : hm.entrySet()){
            heap.add(new int[]{e.getKey(), e.getValue()});
        }
        heap.poll();
        heap.poll();
        System.out.println(Arrays.toString(heap.peek()));


    }
}
