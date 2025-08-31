public class maximumAndMinimunele {
    public static void main(String[] args) {
        int[] arr = {0,5,5,1,1,1,6,3,0,4,5,5,2,1,1,0};    
        int min = arr[0];
        int max = arr[0];
        int maxcount=0;
        int mincount=0;
    
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            } else if (arr[i] > max) {
                max = arr[i];
            }
        }
        for(int i=0;i<arr.length;i++){
            if(arr[i]==min){
                mincount++;
            }
            if(arr[i]==max){
                maxcount++;
            }
        }

        System.out.println("Minimum element: " + min);
        System.out.println("Maximum element: " + max);   
        
        System.out.println("Minicount Frequency: " + mincount);
        System.out.println("Maxicount Frequency: " + maxcount);
        
    }
    
}





