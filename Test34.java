import java.util.Scanner;
public class Test34 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int[] arr=new int[5];
        System.out.println("enter the 5 student data: ");
        for(int i=0;i<arr.length;i++) {
             arr[i]=sc.nextInt();
        }
        for(int j=0;j<=arr.length;j++) {
        System.out.println("the array of student is: "+arr[j]);
        }
    }
    
}
