package SDE1;

public class HeapTreeHardCode {
    public static void main(String[] args) {
        int[] arr = {82,5,25,90,1,9};

        int n = arr.length;
        for(int i =0;i<n/2;i++){
            int leftChild = 2 * i +1;
            int rightChild = 2* i + 2;

            System.out.print("Parent: "+arr[i] +", Left Child: "+arr[leftChild]);
            if(rightChild < n){
                System.out.println(", Right Child: " + arr[rightChild]);
            }
        }
    }
}
