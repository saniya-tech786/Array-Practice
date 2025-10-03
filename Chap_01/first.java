public class first {
    public static void main(String[] args) {
        int[] num={1,2,3,4,5,6};
        // System.out.println(num[0]);

        // // how to change 
        // num[1]=56;
        // System.out.println(num[1]);

        for(int i=0;i<num.length;i++) {
            System.out.print(num[i]+ " ");
        }

        num[0]=50;
        num[1]=100;
        System.out.println("This is For each loop");
        for(int i:num) {
            System.out.print(i+ " ");
        }
    }
}