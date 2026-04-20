// import java.util.Scanner;

// public class funtions {
//     public static void main(String[] args) {
//         int ans = result();
//         System.out.println("result is " + ans);
        
//     }
//     static int result() {
//         Scanner in = new Scanner(System.in);
//         int sum1 = in.nextInt();
//         int sum2 = in.nextInt();
//         int  sum = sum1+sum2;
//         in.close(); 
//         // System.out.println("Sum is :" + result); // 
//         return sum;

// import java.util.Scanner;

///// nothing works after return ////

       
//     } 
    

// }

// class funtions {
//     public static void main(String[] args) {
//         String na = greet("venkey");
//         System.out.println(na);
//     }
//  static String greet(String name){             // One method another method down

//     String    naam = "hello namaste  "  + name;
//     return naam;
//  }
// }
// import java.util.Scanner;

// class funtions {
//     public static void main(String[] args) {
//         Scanner ne = new Scanner(System.in);
//          System.out.println("enter your name");
//         String peru = ne.next(); //venkey
       
         
//         String na = greet(peru);
//         System.out.println(na);
//     }
//  static String greet(String name){             // another method 

//     String    naam = "hello namaste  "  + name;
//     return naam;
//  }
// }

// class funtions {
//     public static void main(String[] args) {
//         String name = "venkey";
//         greet(name);
        
       
//     }
//     static void greet(String naam){
          
//         System.out.println(naam); 
     
//     }
// }

import java.util.Arrays;

////-----------another example where return type-------------Creates new object 
// class funtions {
//     public static void main(String[] args) {
//         String name = "venkey";
//         greet(name);
//         System.out.println(name);
       
//     }
//     static void greet(String naam){
//           naam = "Raviteja" ;
//         Sys  System.out.println(naam); 
     
//     }
         
// }

// class funtions{
//     public static void main(String[] args) {
//         sum(10 , 20);
     

//     }
//     static void  sum(int a, int b){
//         int temp = a;
//         a = b;
//         b = temp;
//        System.out.println(a +","+ b);

//     }
// }
// import java.util.Arrays;
// class funtions {
//     public static void main(String[] args) {
//         int[] arr = {1,2,3,4,99};
//         change(arr);
//         // System.out.println(Arrays.toString(arr));
        
//     }
//     static void change(int[] arr){
//         arr[0] = 100;
        

//     }

// }
//-------------------Scoping---------------------
// class funtions {
//     public static void main(String[] args) {
//         int a = 10;
//         int b = 20;
       
        
//         {
//             a = 100;
//             int c = 40;
//             System.out.println(c);
//         }
//         int  c = 400;
//         System.out.println(a);
//         System.out.println(a + "," +b + "," +c);
//     }
    
   
// }

//-----------Variable lenght aruguments--------------
class funtions {
    public static void main(String[] args) {
        // fun(1 , 2, 33,4,45,55,88);
        fun(0, 7,   "venkey", "raviteja");
      
    }
    static void fun(int a , int b , String ...v){
        System.out.println(Arrays.toString(v));
        
    }
}