import java.util.Scanner;
public class average {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int sum=0;
        System.out.println("enter 10 numbers");
        for(int i=1;i<=10;i++){
            sum += sc.nextInt();
        }
        double average = sum/10.0;
        System.out.println("average=" + average);
    }
    
}
