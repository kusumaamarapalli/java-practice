public class pyramid {
    public static void main(String[] args){
        for(int row=1;row<=5;row++){
            for(int space=1;space<=5-row;space++){
                System.out.print(" ");
            }
            for(int st=1;st<=row;st++){
                System.out.print("*");
            }
            System.out.println();
        }
        for(int row=5;row>=1;row--){
            for(int space=1;space<=5-row;space++){
                System.out.print(" ");
            }
            for(int st=1;st<=row;st++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    
}
