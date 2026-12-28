package DSA.arrays;
public class BasicSyntaxofArray {
    public static void main(String[] args) {
        int [] a = new int[5];
        a[0]= 10;
        a[1]=20;
        a[3]=30;
        a[4]=40;
        a[2]=50;
        //update
        a[2]+=90;
        System.out.println(a[2]);
        int [] b = new int[4];
        a[0]=2;
        a[3]=4;
        a[1]=3;
        a[2]=9;
        for (int ele : a){
            System.out.print(ele+" ");
        }
    }
}
