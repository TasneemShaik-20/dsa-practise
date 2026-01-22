public class practise {
    public static void pairs(int nums[]){
        
        for(int i=0;i<nums.length;i++){
            int start=i;
            for(int j=i+1;j<nums.length;j++){
                int end=j;
                for(int k=start;k<=end;k++){
                    System.out.print(+nums[k]+" ");
            }
            System.out.println();
                }
                
        System.out.println();
        }
    }
    public static void bubbleSort(int arr[]){
        for(int i=0;i<arr.length;i++){
            int minpos=i;
            for(int j=i+1;j<arr.length-1;j++){
                if(arr[minpos]>arr[j]){
                    int temp=arr[minpos];
                    arr[minpos]=arr[j];
                    arr[j]=temp;
                }
            }
        }

    }



    public static void main(String[] args) {

        int arr[]={5,4,1,3,2};
        bubbleSort(arr);
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }

    }
}
