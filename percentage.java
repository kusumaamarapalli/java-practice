import java.util.Scanner;
class percentage{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter obtained marks:");
        int marks = sc.nextInt();
        System.out.print("Enter total marks:");
        int total = sc.nextInt();
        double percentage = (marks * 100.0)/total;
        System.out.println("percentage = "+ percentage + "%");
    }
}