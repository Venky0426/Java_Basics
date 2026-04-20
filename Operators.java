class Operators {
    public static void main(String args[]) {
//  --------Arthemitic Operators ---------
    //     int a = 10;
    //     int b = 70 ;
         
    //     System.out.println("a +b :" + (a+b));
    //     System.out.println("a -b :" + (a -b));
    //     System.out.println("a *b :" + (a*b));
    //     System.out.println("a /b :" + (a/b));
    //     System.out.println("a %b :" + (a%b));
    
    // --------Assignment Operators --------
    //     int f = 10 ;
    //     int b = 40 ;
    //     System.out.println("f+=b :" +(f+=b) );
    // //  System.out.println("f=b:" + (f=b)); 
    //     System.out.println("f==b:" + (f==b));
    //     System.out.println("f-=b:" + (f-=b));
    //     System.out.println("f*=b:" + (f*=b));
 // another method of assigning ... print output after commenting the before code

        // System.out.println("f/=6:" + (f/=6));

    // ---------Relational Operators----------
    // int f = 20;
    // int b  = 100 ;
    //     System.out.println("f>=b:" + (f>=b));
    //     System.out.println("f<=b:" + (f<=b));
    //     System.out.println("f!=b:" + (f!=b));
    //     System.out.println("f>b:" + (f>b));
    //     System.out.println("f<b:" + (f<b));
    //     System.out.println("f==b:" + (f==b));

//  -----------Logical Operators---------
//   ----ONLY WORKS WITH BOOLEAN VALUES-------
            // Boolean a = true ;
            // Boolean b = false ;

            // System.out.println("a && b :" + (a&&b));
            // System.out.println("a || b :" + (a||b));
            // System.out.println("!a :" + (!a));

    // ---------Unary Operators-----------

            //    int a = 8 ;
            //    System.out.println("Post Increment :" + (a++)); // 9 but prints 8
            //    System.out.println("Pre Increment :" + (++a)); // 10 prints
            //    System.out.println("Post decrement :" + (a--)); // 9 but prints 10 
            //    System.out.println("Post decrement :" + (--a)); // 8 prints
            
           // // Example 2 : /////
        //    int a = 10 ;
        //    int b = 11 ;
        //    System.out.println(a++);
        //    System.out.println(++a);
        //    System.out.println(b--);
        //    System.out.println(--b);

    //    ---------Ternary Operator---------

            //   int a = 10 ,  b = 11 , max; 

            //   max = (a>b) ? a : b ; 
            //   System.out.println("Ternary Operation :" + (max));

            // ----Example 2---
                  int a1 = 10 , a2 = 11 , min ;

                  System.out.println("a1 value :" +(a1));
                  System.out.println("a2 value :" +(a2));

                  min = (a1<a2) ? a1 : a2 ;
                 System.out.println(min);
        
    //------------Bitwise operators------ 

                  int a = 9 , b = 2 ;
                  System.out.println("Bitwise or :"+ (a|b));
                  System.out.println("Bitwise and :"+ (a&b));
                  System.out.println("Bitwise not :"+ (a^b));
                 System.out.println("Bitwise leftshift :"+ (a<<1));
                  System.out.println("Bitwise left shift :"+ (b<<2));
                  System.out.println("bitwise right shift :"+(a>>1));
                  System.out.println("bitwise right shift :"+(b>>2));
                    

      
    }
}