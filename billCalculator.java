import java.util.*;
public class billCalculator {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int totalBill=0;
        System.out.println("enter the item ");
        int item=sc.nextInt();
        for(int i=0;i<item;i++){
            System.out.println("enter the price of itme " + i + ": ");
            int price= sc.nextInt();
            if(price<=50){
                System.out.println(" free item");
            } else{
                totalBill +=price;
            }
        }
        System.out.println("total bill   " + totalBill);       
        
    }
    
}
