import java.util.*;
public class even {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0){
            int even = 0;
            int odd = 0;
            int n = sc.nextInt();
            int[] arr = new int[n];
            arr[n] = sc.nextInt();
        
        for(int i=0;i<n;i++){
            if(arr[i] % 2 == 0){
                even++;
            }
            else{
                odd++;
            }
        }
        int evenPairs = even*(even-1)/2;
        int oddPairs = odd*(odd-1)/2;
        int total = evenPairs + oddPairs;
        System.out.println(total);
            }  
          }
    
}
