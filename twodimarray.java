import java.util.*;
public class twodimarray {
    
        // public static void noofSeven(int array[][],int n){
        //     int count=0;
        //     int p=array.length;
        //     int q=array[0].length;
        //     for(int i=0;i<p;i++){
        //         for(int j=0;j<q;j++){
        //             if(array[i][j]==n){
        //                 count++;
        //             }
        //         }

        //     }System.out.println(count);
        // }

        public static int sumofnumbers(int array[][]){
            int i=1;
            int n=array[0].length;
            int sum=0;
            for(int j=0;j<n;j++){
                sum=sum+array[i][j];
            }
            return sum;
        }
        
    public static void main(String[] args) {
        // int array[][]={{4,7,8},
        //                { 8,8,7},
        //                 {7,7,7}};

        // noofSeven(array,7);
        
        int array[][]={{1,4,9},
                       {11,4,3},
                       {2,2,3}};
       
        System.out.println(sumofnumbers(array));
                 
    }

}
