/*Print unique unsorted array Accept data in an array having duplicate value. 
You need to print unique array using only 2 loop . Input 3, 5, 3, 7, 9, 7, 3, 1 
output1,3, 5,7,9 */


import java.util.Arrays;
class UniqueSortedArray {
    public static void UniqueSortedArray(int [] arr){
        Arrays.sort(arr);
       
        
        for(int i=0;i<arr.length;i++ ){
         boolean Duplicate  = false;
            for(int j =0;j<i;j++){
            if(arr[i] == arr[j]){
                Duplicate = true;
                break;
            }
            
            }
            if(!Duplicate){
                System.out.print(arr[i]+" ");
            }
        }
    }
    public static void main(String[] args) {
     
        
        int [] arr = {3,5,3,7,9,7,3,1};
        UniqueSortedArray(arr);
    }
}