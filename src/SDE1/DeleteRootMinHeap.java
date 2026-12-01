package SDE1;


import java.util.Arrays;

public class DeleteRootMinHeap {
    private static int delRoot(int[] heap, int n){
        heap[0] = heap[n-1];
        n--;

        int p =0;
        while(2 * p +1 <n ){
            int c = 2 * p +1;
            if(c + 1 < n && heap[c+1] < heap[c]) c++;
            if(heap[p] < heap[c]) break;

            int temp = heap[p];
            heap[p] = heap[c];
            heap[c] = temp;

            p = c;
        }
        return n;
    }

    public static void main(String[] args) {
        int[] head = {1, 3, 9, 7, 4};


        int n = delRoot(head, head.length);
        System.out.println(Arrays.toString(Arrays.copyOf(head, n)));
    }
}
