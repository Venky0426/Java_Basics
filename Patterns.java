//--------Example One //------------

// public class Patterns {
//     public static void main(String[] args) {
//         int n =5;
//         for(int i=0; i<n; i++){
//             for(int j=0; j<n ; j++){
//                 System.out.print("*");

//             }
//             System.out.println();
//         }
        
//     }
    
// }
//-------------Example two------------------------

// class Patterns{
//       public static void main(String[] args) {

//            pattern(4);
            
        
//       }
//       static void pattern(int n){
//         for(int i=1; i<=n; i++){
//             for(int j=1; j<=i ; j++ ){
//                 System.out.print("*");

//             }
//             System.out.println();
//         }

//       }
// }

// class Patterns{
//       public static void main(String[] args) {

//            pattern(4);
//            /*
//            ****
//            ***
//            **
//            *
           
//            */
            
        
//       }
//       static void pattern(int n){
//         for(int i=1; i<=n; i++){
//             for(int j=n; j>=i;  j--){
//                 System.out.print("*");
//             }
//             System.out.println();

//         }

        

//       }
// }



// class Patterns{
//       public static void main(String[] args) {

//         //    pattern(4);
//            /*
//           *******
//           *      *
//           *      *
//           *      *
//           *******
//            */
//             for(int row=0; row<5; row++)  {
//             for(int col=0; col<5; col++){
//                 if(row==0|| row==4 || col==0||col==4  ){
//                     System.out.print("*");
//                 }
//                     else{
//                     System.out.print(" ");
//                 }
//             }
//              System.out.println();
//         }
        

//       }
        
// }
//   class Patterns{
//       public static void main(String[] args) {
//         int n = 5;

//         //    pattern(4);
//            /*
//                   *
//                  **
//                 ***
//                ****
//               *****
//            */
//            for(int row = 1; row <= n; row++) {

//             // print spaces
//             for(int space = 1; space <= n - row; space++) {
//                 System.out.print(" ");
//             }

//             // print stars
//             for(int col = 1; col <= row; col++) {
//                 System.out.print("*");
//             }
                                 
//             System.out.println();
//         }
        

//       }
        
// }

/*
    *
   ***
  *****
 *******
*********
*/