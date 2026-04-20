//----------if-----------------
// class Conditional {
//     public static void main(String[] args) {
//         int a = 10, b = 40;
//         if (a * b < 40) {
//             System.out.println("a*b is greater than 40 ");

//         } 

//     }
// }
////-------------if-else----------
// class Conditional {
// public static void main(String[] args) {
// int a = 10, b = 40;
// if (a * b < 40) {
// System.out.println("a*b is greater than 40 ");

// } else {
// System.out.println("a*b is less than 40");
// }

// }
// ------------if -else-if ladder------------

// class Conditional {
// public static void main(String[] args) {

// int a = 20, b = 40, x;
// x = a + b;
// if (x > 60) {
// System.out.println("X is greater than 60");
// } else if (x < 60) {
// System.out.println("x is less than 60");
// } else if (x == 60) {
// System.out.println("x is equal to 60");

// } else if (x >= 60) {
// System.out.println("X is greater than equal to 60");
// } else {
// System.out.println(x);
// }

// }
// }

// -------------Nested if -------------------

// class Conditional {

// public static void main(String[] args) {
// String a = "Venkey";
// String b = "Guru Shiva R";
// if (a == "Venkey HM") {
// System.out.println("Venkey is weak in coding");
// if (b == "Guru Shiva R") {
// System.out.println("They are strong in coding");
// } else {
// System.out.println("bad");
// }

// } else {
// System.out.println("Very bad");
// }

// }
// }
// -----------Switch case --------------
class Conditional {
    public static void main(String[] args) {
        int day = 10;
        switch (day) {
            case 1:
                System.out.println("10");
                break;
            case 2:
                System.out.println("tue");
                break;
            case 3:
                System.out.println("wed");
                break;
            default:
                System.out.println("case does not match");

        }
    }
}