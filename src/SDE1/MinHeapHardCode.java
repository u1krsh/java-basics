package SDE1;

import java.util.Arrays;

public class MinHeapHardCode {
    public static void main(String[] args) {
        int[] arr = {82,5,25,90,1,9};

        int n = arr.length;

        for(int i = ( n-1); i >= 0; i--){
            int c = i;
            int p = (c-1)/2;

            while(c < n && arr[c] < arr[p]){

                int temp = arr[c];
                arr[c] = arr[p];
                arr[p] = temp;

                p= c;
                c = 2 * p +1;
                if(c +1 < n && arr[c+1] < arr[c]) c++;

            }
        }

        System.out.println(Arrays.toString(arr));
    }
}
