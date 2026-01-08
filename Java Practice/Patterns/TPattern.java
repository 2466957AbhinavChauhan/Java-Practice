
import java.util.*;
public class TPattern
{
	public static void main(String[] args) {
// 	 int n =5;
  Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number: ");
        int n = sc.nextInt();

        if(n%2==0){
            
            for(int i=0 ; i<=n;i++){
            System.out.print("* ");
        }
        }
        
        else{
           for(int i=0 ; i<n;i++){
            System.out.print("* ");
        } 
        }
        

        System.out.println();

        for(int i =0 ; i<n-1 ;i++){
            for(int j =0 ; j<n; j++){
                if(j==(n/2)){
                    System.out.print("* ");
                }
                else{
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
        
    
	}
}