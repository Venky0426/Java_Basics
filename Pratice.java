// class Pratice {
//     public static void main(String args[]) {
//         // Byte aa = 7;
//         // short bb = 8 ;

    
//         // int a = 4;
//         // float b= 23.f;
//         // long c = 2322;
//         // double d = 10.7677d ;
//         // char A = 'k' ; 

//         // System.out.println(a);
//         // System.out.println(b);
//         // System.out.println(c);
//         // System.out.println(d);
//         // System.out.println(A);
//         // System.out.println(aa);
//         // System.out.println(bb);
//         // System.out.println(Integer.MIN_VALUE);
        
//         // System.out.println(Integer.MAX_VALUE);

//         // int a = 3;
//         // int b = 4;
//         // int sum = a+ b ; 
//         // // + , - , * , / , % 
//         // System.out.println("SUM OF A + B :" + (sum));

//         // int a = 5;
//         // int b = 7 ;
//         // // -= , +=, *= , = , /= , %=
//         // System.out.println(" a += b :" + (a+=b)) ;
//         // System.out.println(" a %= b :" + (a%=b)) ;
//         // System.out.println("a-= 3 :" +(a-=3));


//         // int a = 11;
//         // float b = 12.223f ;
//         // Boolean c =  true ;
//         //  == , >= , <= , ! = 
//         // System.out.println("a>=b :" + (a>=b));
//         // System.out.println("a!=b :" + (a!=b));
//         // System.out.println(c);

//         // Boolean a = true ;
//         // System.out.println(a);

//         int a = 10;
//         double b = a ;
//         System.out.println(b);

//         double c = 10876.d ;
//         long d = (long) c ;
//         System.out.println(d);

       




//     }
// }
// class Pratice {
//     public static void main(String args[]) {
//        int x = 5 + 3 * 2 - (10 / 5) % 3;
//        System.out.println(x);


//     }
    
    
// } 

// import java.util.Scanner;

// public class Pratice {
//     public static void main(String[] args) {
//         System.out.println("Enter the inuput number"); 
//         Scanner sc = new Scanner(System.in) ;
//         int a = sc.nextInt() ;
        
//         if(a % 2 == 0) {
//             System.out.println("leap year" );
            
//         }
//         else {
//             System.out.println("not a leap year");
//         }
//          sc.close();
// }
    
// }


// class Pratice {
//     public static void main(String[] args) {
//         int units = 385, amt ;
//         if(units  <= 400){
//             amt = units*0.80+ units*0.90+units-300*1.0;
//             if(units>400){
//                 System.out.println(units*0.90);
//                 if(units<400) {
//                     System.out.println(units-300*100);
//                 }
//             }
//         }
//     }
// }
//--------------Pattren--------------
// class Pratice{
//     public static void main(String[] args) {
//         int n= 4;
//         for(int i=1; i<=n; i++){
//             for(int j=1; j<=i; j++) {
//                 System.out.print("*");
//             }
//             System.out.println();
//         }
//     }
// }
//--------------INPUT-------------
// import java.util.Scanner;

// class Pratice {
//     public static void main(String[] args) {
//         Scanner input = new Scanner(System.in);

//         int a = input.nextInt();
//         int b = input.nextInt();

//         if (a < b) {
//             System.out.println("A is less than or equal to B");
//         } else if (a > b) {
//             System.out.println("A is greater than or equal to B");
//         } else {
//             System.out.println("Unexpected case"); 
//         }

//         input.close();
//     }
// }

// import java.util.Scanner;

// class  Pratice {
//     public static void main(String args[]) {
//         Scanner input = new Scanner(System.in) ;
//         int a = input.nextInt();
//         int b = input.nextInt();
//         System.out.println("a+b = " + a+b);
//         input.close();


//     }
// }

// import java.util.Scanner;

// class Pratice {

//     public static void main(String[] args) {
//         // Scanner input = new Scanner(System.in);
//          double a = 89.00d;// input.nextDouble() ;
//         int b =   (int) a ;
//         System.out.println(b);
//         // input.close();
//     }
// }

// import java.util.Scanner;

// class Pratice {
//     public static void main(String[] args) {
//         Scanner input = new Scanner(System.in);
//         int a = input.nextInt();
//         int b = input.nextInt();
//         int c = input.nextInt();
//         int max = 0;
//       if(a > b){
//         max = a  ;
        

//       } else{
//         max = b;
//       } if (c > max){
//         max = c;

//       } 
//       System.out.println(max);
//     input.close();
//     } 
   
//  }
// import java.util.Scanner;
// class Pratice {
//     public static void main(String[] args)
//      {
//         Scanner in = new Scanner(System.in) ;
//         char ch = in.next().trim().charAt(0);
//         if(ch >= 'a' && ch<= 'z') {
//             System.out.println("lower case");
//             }
//             else {
//                 System.out.println("Upper case");
//             } 
//            in.close();
        
//     }
// }

// import java.util.Scanner;

// class Pratice {
//     public static void main(String[] args) {
//         Scanner in = new Scanner(System.in);
        
//         int pre = 0 ;
//         int cur = 1 ;
//         int n = in.nextInt() , temp ; 

     
//         //  System.out.print( + a + "" + b);
//         for(int i=0; i<=n; i++){
//             System.out.print(pre + " ,");
//                temp = cur +pre ;
//                cur = pre;
//                pre = temp;

        

//         }
//         in.close();
//     }
// }
//----------------
// import java.util.Scanner;
// class Pratice {
//     public static void main(String[] args) {
//         Scanner in = new Scanner(System.in);
//         int n = in.nextInt();
//         int a = 0;
//         int b = 1 ;
//         for(int i = 0 ; i<n; i++){
//             System.out.println(a);
//              int temp = b+a ;
//              b = a;
//              a = temp ;

//         }
        
         
//     }
    
// }
// //---------------Count the repeated numbers-------------------
// // class Pratice {
// //     public static void main(String[] args) {
// //         int n = 13839 ;
// //         int count = 0  , rem ;

// //         while(n>0){
// //            rem = n%10 ;
// 

// //            if(rem == 3){
// //             count++ ;
        
// //            }
// //            n = n/10; 

// //         }
// //         System.out.println(count);
// //     }
// // }
// public class Pratice {

//     public static void main(String[] args) {
//         int n = 23597 , rem;
//         int ans = 0;
        
//         while(n>0){
//             rem = n%10 ; //235.9
//              n=n/10; //2359
//             ans = ans*10 + rem;
            
            
//         }
//              System.out.println(ans);
//     }
// }

// public class Pratice {

//     public static void main(String[] args) {
//         int n = 257282;
//         int rem;
//        int  count = 0;
//         while(n>0){
//             rem = n%10;
//            n=n/10;
//             if(rem==2){
//                 count++;

//             }
             
//         } 
//         System.out.println(count);
//     } 
// }


//------------print prime number or not------------
// import java.util.Scanner;
// class Pratice{
//     public static void main(String[] args) {
//         System.out.println("Enter the number");
//         Scanner input = new Scanner(System.in);
//         int n = input.nextInt();
//         boolean ans = prime(n);
//         System.out.println(ans);


//     }
//     static boolean prime(int n){
//         if(n<1){
//             return false;

//         }
//         int a= 2;
//         while(a*a <=n){
//             if(n%a==0){
//                 return false;

//             }
//             a++;
//         }


//         return true;
//         }
//     }
// class Pratice {
//     public static void main(String[] args) {
//         Pattren(4);
        
//     }

//     static void Pattren(int n){
//         for(int row=1; row<=n; row++){
//             for(int col=1; col<=row; col++){
//                 System.out.print("*");
//             }
//             System.out.println();

//         }
//     }
// }
// import java.util.Scanner;
// public class Pratice {

//     public static void main(String[] args) {
//         Scanner input = new Scanner(System.in);
//         System.out.println("Enter the radius");
//         int radius =  input.nextInt();
//         double pi = 3.14;
//         double result = pi*radius*radius;
//         System.out.println(result);
//          input.close();
//     }
 
// }

// class Pratice{
//     public static void main(String[] args) {
//         int n = 4;
//         for(int row=1; row<=n; row++){

//             for(int col=1; col<=row; col++){
//                 System.out.print("*");

//             }
//             System.out.println();
//         }
//     }
// }

//  class Pratice {

//     public static void main(String[] args) {
//         for(int i =1; i<=4; i++){
//             for(int j=1; j<=4; j++){
//                 System.out.print("*");

//             }
//            System.out.println(); 
//         }
//     }
// }
// import java.util.*;
// class Pratice{
//     public static void main(String[] args) {
//         int[] arr = new int[5];
//         Scanner sc = new Scanner(System.in);
//         arr[0] = sc.nextInt();
//         arr[1] = sc.nextInt();
//         arr[2] = sc.nextInt();
//         arr[3] = sc.nextInt();
//         arr[4] = sc.nextInt();

//         System.out.println(Arrays.toString(arr));
//     }

// }
// import java.util.*;
// class Pratice {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int[] arr = new int[5];

//         for(int i=0; i<arr.length;i++){
//             arr[i] =sc.nextInt();

//         }
//         for(int i=0; i<arr.length;i++){
//             System.out.print(arr[i] + "  ");
//     }
// }
// }

// import java.util.*;
// class Pratice {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int[] arr = new int[5];

//         for(int i=0; i<5;i++){
//             arr[i] =sc.nextInt();

//         }
//         for(int i=0; i<5;i++){
//             System.out.print(arr[i] + "  ");
//     }
// }
// }

//--------2D Array-----------------
// class Pratice{
//     public static void main(String[] args) {
//         // int[][] arr = new int[3][];
//         int[][] arr = new int[][] // we cannot add here size of row and col 
//         {
//             {1, 2, 3},
//             {2 , 4 },
//             {2 , 3, 4, 4,}
//         };
//         System.out.println(arr[0][2]);
//     }
// }


// class Pratice{
//     public static void main(String[] args) {
//         // int[][] arr = new int[3][];
//         int[][] arr = {
//             {1, 2, 3},
//             {2 , 4 },
//             {2 , 3, 4, 4,}
//         };
//         System.out.println(arr[0][2]);
//     }
// }
// class Pratice {
//     public static void main(String[] args) {
//         int[][] arr = {
//             {1, 2, 3},
//             {4, 5, 6, 7},
//             {8, 9}
//         };

//         for (int i = 0; i < arr.length; i++) {
//             for (int j = 0; j < arr[i].length; j++) {
//                 System.out.print(arr[i][j] + " ");
//             }
//             System.out.println();
//         }
//     }
// }
// import java.util.*;
// class Pratice{
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int[][] arr = new int[3][2];

//         for(int row=0; row<3; row++){
//             for(int col=0; col<2; col++){
//                arr[row][col] = sc.nextInt();

//             }
//         }
//         for(int row=0; row<3; row++){
//             for(int col =0; col<2; col++){
//                 System.out.print(arr[row][col] + "  ");
//             }
//             System.out.println();
//         }
//     }
// }

// import java.util.*;
// class Pratice{
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int[][] arr = new int[3][2];

//         for(int row=0; row<arr.length; row++){
//             for(int col=0; col<arr[row].length; col++){
//                arr[row][col] = sc.nextInt();

//             }
//         }
//         for(int row=0; row<arr.length; row++){
//             for(int col =0; col<arr[row].length; col++){
//                 System.out.print(arr[row][col] + "  ");
//             }
//             System.out.println();
//         }
//     }
// }
// import java.util.*;
// import java.util.ArrayList;
// class Pratice{
//     public static void main(String[] args) {
//         ArrayList<Integer> List = new ArrayList<>();
//         Scanner sc = new Scanner(System.in);

//         for(int i =0; i<5; i++){
//             List.add(sc.nextInt());
//         }
//         System.out.println(List);
//         for(int i =0; i<5; i++){
//             System.out.println(List.get(i));
//         }
        
//     }
// }

// 
// class Pratice{
//     public static void main(String[] args) {
//        int s = 0;
//        for(int i=1; i<=3; i++){
//          for(int j =0; j<=s; j++){
//             System.out.print(" ");

//          }
         
//          System.out.println("*");
//          s +=4;
//        }
       

            

        
//     }
// }

// import java.util.Arrays;
// import java.util.Scanner;

// class Pratice{
//    public static void main(String[] args){
//       int[] arr = new int[5];
      // Scanner sc = new Scanner(System.in);
       
      // for(int i=0; i<arr.length; i++){
      //    arr[i]=sc.nextInt();
      // }
      // for(int i=0; i<arr.length; i++){
      //    System.out.println(arr[i] + "");
      //    arr[3]= 99;
         
      // }
//       arr[0] = 1;
//       arr[1] = 1;
//       arr[2] = 1;
//       arr[3] = 1;
//       arr[4] = 1;
//       System.out.print(Arrays.toString(arr));

//    }
// }

// import java.util.Scanner;

// class Pratice{
//    public static void main(String args[]){
      // int[][] arr = new int[3][3];
   //    Scanner sc = new Scanner(System.in);
   //    for(int i=0; i<3; i++){
   //       for(int j=0; j<3; j++){
   //          arr[i][j]= sc.nextInt();

   //       }
   //    }
   //    for(int i=0; i<3;i++){
   //       for(int j=0; j<3;j++){
   //          System.out.print(arr[i][j]);
   //       }
   //    }
   //    System.out.print( " ");
//    int[][] arr = {
//       {1, 2, 3,},
//       {2 , 4, 5},
//       {2, 4, 7,}


//    };
//    for(int i=0; i<arr.length; i++){
//       for(int j =0; j<arr.length; j++){
//          System.out.println(arr[i][j]);
//       }
//       System.out.print(" ");

//    }
//   }
// }

// import java.util.ArrayList;
// import java.util.Scanner;

// class Pratice{
//    public static void main(String[] args){
//    //    ArrayList<Integer> List = new ArrayList<>();
//    //    List.add(2);
//    //    List.add(5);
//    //    List.add(5);
//    //    List.add(2);
//    //    List.add(2);
//    //    List.add(2);
//    //    List.remove(2);
//    //    List.set(2 , 7);
//    //    System.out.println(List.contains(4));

//    //  System.out.println(List);
//    ArrayList<Integer> List = new ArrayList<>();
//     Scanner sc = new Scanner(System.in);
//     for(int i =0; i<5; i++){
//       List.add(sc.nextInt());
//     }
//     System.out.println(List);
//     for(int i=0; i<5; i++){
//       System.out.println(List.get(i));
//     }
//    }
// }
// import java.util.ArrayList;
// import java.util.Scanner;
// class Pratice{
//    public static void main(String[] args){
//       ArrayList<ArrayList<Integer>> List = new ArrayList<>();
//       Scanner sc = new Scanner(System.in);
//       for(int i =0; i<5 ; i++){
//          List.add(new ArrayList<>());
//       }
//        for(int i=0; i<5; i++){
//          for(int j=0; j<5; j++){
//             List.get(i).add(sc.nextInt());
//          }
//        }
//        System.out.print(List);
//    }
// }
// class Pratice{
//    public static void main(String[] args) {
//       pattern(5);
      
//    }
//    static void pattern(int n){
//       for(int i =0; i<n; i++){
//          for(int j=0; j<=i; j++){
//             System.out.print("*");
//          }
//          System.out.println(" ");
//       }
//    }
// }

import java.util.Scanner;

class Pratice{
    public static void main(String[] args) {
      Scanner sc =  new Scanner(System.in);
      System.out.println("Enter the numbers of plants");
      int n = sc.nextInt();
      sc.close();
    }
}

