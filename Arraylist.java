// // import java.util.*;
// // public class Arraylist {
// //     public static void main(String[] args) {
// //         ArrayList<Integer> List = new ArrayList<>(2);
// //         List.add(979);
// //         List.add(44);
// //         List.add(9579);
// //         List.add(44);
// //         List.add(959);
// //         List.add(56);
// //         List.add(56);
// //         System.out.println(List);
// //         System.out.println(List.get(6));
// //         System.out.println(List.contains(44));
// //          System.out.println(List.contains(43));
// //         List.set(0, 99);
// //         List.remove(2);
// //         System.out.println(List);

        
// //     }
    
// // }


// import java.util.*;
// public class Arraylist {
//     public static void main(String[] args) {
//         ArrayList<Integer> List = new ArrayList<>(2);
//         Scanner sc = new Scanner(System.in);
//         for(int i=0;i<5; i++){
//             List.add(sc.nextInt());

//         }
//         // System.out.println(List);
//         for(int i=0;i<5; i++){
//             System.out.println(List.get(i)); 

//         }

        
//     }
    
// }
//-----------Multidimentional array list----------------------------
// import java.util.ArrayList;
// import java.util.*;

// class Arraylist {
//     public static void main(String[] args) {
//         ArrayList<ArrayList<Integer>> list = new ArrayList<>();
//         Scanner in = new Scanner(System.in);

//         for(int i=0; i<3; i++){
//             list.add(new ArrayList<>());

//         }
//         for(int i =0;i<3; i++){
//             for(int j=0; j<3; j++){
//                 list.get(i).add(in.nextInt());

//             }
            
//             System.out.println(list);
//         }
       
//     }
// }
// import java.util.ArrayList;
// import java.util.*;
// class Arraylist{
//     public static void main(String[] args) {
//         // int[] arr = new int[5];
//         int[] arr = {1 , 5, 7, 78, 90};
//         Scanner sc = new Scanner(System.in);
//             // arr[0] =sc.nextInt();
//             // arr[1] =sc.nextInt();
//             // arr[2] =sc.nextInt();
//             // arr[3] =sc.nextInt();
//             // arr[4] =sc.nextInt();
//         swap(arr, 1, 3);
//         System.out.println((Arrays.toString(arr)));
//         reverse(arr);
//         System.out.println((Arrays.toString(arr)));


//     }
//     static void reverse(int[] arr){
//         int start = 0;
//         int end = arr.length-1;

//         while(start < end){
//             swap(arr , start , end);
//             start++;
//             end--;
//         }
//     }
//     static void swap(int[] arr , int index1, int index2){
//         int temp = arr[index1];
//         arr[index1] = arr[index2];
//         arr[index2] = temp ;
//     }
// }

// import java.util.ArrayList;
// import java.util.*;
// class Arraylist{
//     public static void main(String[] args) {
//         int[] arr = {1,2,3,45, 70};
//         System.out.println(max(arr, 1, 3));

//     }
//     static int max(int[] arr ,int start , int end){
//         int maxv = arr[0];
//         for(int i=start; i<end; i++){
//             if(arr[i] > maxv){
//                 maxv = arr[i];

//             }

//         }
//             return maxv;
//     }
      
// }





