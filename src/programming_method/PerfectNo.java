package programming_method;
import java.util.Scanner;
public class PerfectNo {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter No:");
		int num=sc.nextInt();
		System.out.println(perfectNo(num));
		

	}
	
	public static int perfectNo(int num) {
		int den=1;
		int sum=0;
		while(den<num) {
			if(num%den==0) {
				int fact=den;
				System.out.println("factor: "+fact);
				sum=sum+fact;
			}
			den++;
		}
		
		
		
		return sum;
	}

}
