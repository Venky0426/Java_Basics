// class linearsearch {
//     public static void main(String[] args) {
//         int[] nums = {19, 7, 6, 9, 3, 44, 5 , 66};
//         int target = 44;
//         int result = linear(nums, target);
//         System.out.println(result);
        
//     }
//     static int linear(int[] arr, int target){
//         if(arr.length == 0){
//             return -1;
//         }
//         for(int i =0; i<arr.length; i++){
//             int element = arr[i];
//             if(target == element){
//                 return element;
                
//             }
                
//         }
//         return -1;

//     }
// }

// class linearsearch{
//     public static void main(String[] args) {
//         String str = "venkey";
//         char ch = 'n';
//         System.out.println(search(str, ch));
        
//     }
//     static boolean search(String str , char ch){
//         if(str.length() == 0){
//             return false ;
//         }
//         for(int i=0;i<str.length(); i++){
//             if(ch == str.charAt(i) ){
//                 return true;
//             }
//         }
//         return false;
//     }
// }

// class linearsearch {
//     public static void main(String args[]){
//         int[] arr = {10, 20, 30 , -7 , 3, 4};
//         System.out.println(min(arr, 0));
//     }
//     static int min(int[] arr, int ans){
//         if(arr.length ==0){
//             return -1;
//         }
//         ans = arr[0];
//         for( int i=0; i<arr.length; i++){
//             if(arr[i] <= ans){
//                 ans = arr[i];
//             }
            
//         }
//         return ans;

        
//     }
// }
class linearsearch{
    public static void main(String[] args) {
        int[][]  arr = {{18, 20},
                        {1, 5 , 8 , 10},
                        {18 , 20 , 16},
                        {10, 15, 9, 26}
    
    
    
    };
    // int target = 8;
    System.out.println(search(arr , 8));


        
    }
    static int search(int[][] arr, int target){
        for(int i=0;i< arr.length; i++){
            for(int j =0; j<arr[i].length; j++){
                if(target == arr[i][j]){
                    System.out.println("The target element is" +  arr[i][j]);
                }
            }
        }
        return target;
    }
}