import java.util.*;
public class shiftElement {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the array");
        int size=sc.nextInt();
        int arr[]=new int[size];
        System.out.println("enter" + size + "element");
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        int first = arr[0]; 
        for (int i = 0; i < size - 1; i++) {
            arr[i] = arr[i + 1]; 
        }
        arr[size - 1] = first;  
        System.out.println("Array after left shift:");
        for (int i = 0; i < size; i++) {
            System.out.print(arr[i] + " ");
        }

    }
    
}
