//this basic to learn recursion dry run is in note book.
import java.util.Scanner;

class GFG {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        
        System.out.print(Recursion(n));
        
        
    }
    public static int Recursion(int n){
       
        if(n==0){
            return 0;
        }
       
        return n+Recursion(n-1);
    }
}
