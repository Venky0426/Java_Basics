import java.util.Scanner;;
class Nestedswitch {
    public static void main(String[] args) {
     Scanner in = new Scanner(System.in);
    int day = in.nextInt();
    String dept = in.next();
    switch(day) {
        case 1 :
            System.out.println("Weekday");
            break ;
        case 2 :
            System.out.println("weekend");
            
        switch(dept) {
            case "IT" :
                System.out.println("Software");
                break ;
            case "Management" :
                System.out.println("Accounts");
                break;
            default :
                System.out.println("Not a valid value");

            }
            break ;
        default :
               System.out.println("enter the vaild day");


    }
    in.close();


    }
    

}