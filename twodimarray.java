import java.util.*;
public class twodimarray {
    public static void findNum(int matrix[][],int key){
       int n=matrix.length;
       int m=matrix[0].length;
       
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(key==matrix[i][j]){
                    System.out.println("found key at index ("+i+","+j+")");
                }
            }
        }System.out.println("index not found!");
    }


     public static void main(String[] args) {
        
        int matrix[][]={{33,41,61},
                        {45,81,22},
                        {55,59,91}};
        int key=96;
         findNum(matrix, key);    
                 
    }

}
