import java.util.Scanner;
public class Calculator{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		char choice;
		do{
		System.out.println("Enter first value");
		int a=sc.nextInt();
		System.out.println("Select operator which you want to perform a task(+,-,*,/,%):");
		char op=sc.next().charAt(0);
		System.out.println("Enter second value");
		int b=sc.nextInt();

		switch(op){
			case '+':
				System.out.println("Addition="+(a+b));
			break;
			case '-':
				System.out.println("Substraction="+(a-b));
			break;
			case '*':
				System.out.println("Multiplication="+(a*b));
			break;
			case '/':
				System.out.println("Division="+(a/b));
			break;
			case '%':
				System.out.println("Mod="+(a%b));
			break;
			default:
				System.out.println("Select correct operator");
			break;
		}
		
            System.out.println("Do you want to perform another operation? (y/n):");
            choice = sc.next().charAt(0);
	  }while(choice=='Y' || choice=='y');

	}
}