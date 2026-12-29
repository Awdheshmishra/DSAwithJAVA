package DSA.arrays;
public class maxInarray {
    public static void main(String[] args) {
        int[] arr = {23,54,54,1,2,3,6};
        int mx= arr[0];  //Integer.MIN_VALUE;
        for ( int i=1; i<arr.length; i++) {
            if (arr[i] > mx) {//for maximum value
                // if (arr[i]<mx)   for minimum value
                mx = arr[i];
            }
        }
        System.out.println(mx);
    }
}
