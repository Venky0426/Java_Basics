import java.util.Scanner;

// public class Questions {
//     public static void main(String[] args) {
//         Scanner in = new Scanner(System.in);
//         int n = in.nextInt();
//         boolean ans = primeis(n);
//         System.out.println(ans);

//     }
//     static boolean primeis(int n){
//        if(n <=1){
//         return false ;
        
//        }s
//        int c = 2 ;
//        while(c*c <=n){
//         if(n%c==0){
//             return false;
//         }
//         c++;
//        }
       
//         return c*c>n;
       
//     }
// }

//---------Amrstrong-------------
class Questions{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        boolean ans = Amrstrong(n);
        System.out.println(ans);
    }
    static boolean Amrstrong(int n){
        int sum = 0;
        int  original = n;
        while(n>0){
            int rem = n%10; // 
            n = n/10; 
            sum = sum + rem*rem*rem;

        }
        if (sum == original){
            return true ;

        }
        return false;


    }
}
