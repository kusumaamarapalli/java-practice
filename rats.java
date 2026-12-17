import java.util.*;
public class rats {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int r = sc.nextInt();
        int u = sc.nextInt();
        int N = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        int req = r*u;
        int current_sum = 0;
        for(int i=0;i<n;i++){
            current_sum += arr[i];
            if(current_sum >= req){
                System.out.println(i);
            }
        }
    }
}
