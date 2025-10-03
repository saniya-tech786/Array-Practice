
import java.util.*;
public class second {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the array element ");
        int size=sc.nextInt();

        int age[]=new int[size];
        for(int i=0;i<size;i++) {
            age[i]=sc.nextInt();
        }
        System.out.println("Student list: ");

        for(int i:age) {
            System.out.println(i);
        }

    }
    
}
