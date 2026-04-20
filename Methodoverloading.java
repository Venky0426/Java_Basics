// class Methodoverloading {
//     public static void main(String[] args) {
        
//     }
//     static void fun(int a ){
//         System.out.println(a); 
//    //--------Overloading with same method---------------
//     }
//    static void fun(int a) {
//     System.out.println(a);
//    }
// }

/// Can be used same funtion with differnt parameters
// class Methodoverloading {
//     public static void main(String[] args) {
//         fun(10);
//         fun("raviteja" , 20);
        
//     }
//     static void fun(int a ){
//         System.out.println(a);
//     }
//    static void fun(String name , int a) {
//     System.out.println(a + "" + "," + name);
//    }
// }

// another example 
class Methodoverloading{
    public static void main(String[] args) {
       int ans = fun(10 , 20 ,30);
       System.out.println(ans);

        
    }
    static int fun(int a , int b){
        return a+b;
    }
    static int fun(int a , int b , int c){
        return a+b+c;
    }
}