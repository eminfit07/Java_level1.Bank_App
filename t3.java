import java.util.Scanner;
public class t3{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Log in with your password");
            int a = input.nextInt();
            if(a == 7){
                while (true){
            
                System.out.println("Welcome Back sir");
                System.out.println("Show my Balance(a): |  Send Money(b): |  Exit(q): ");
                char d = input.next().charAt(0);
                if(d == 'a'){
                    while(true){
                    int balance = 999;
                    System.out.println("Your Balance " + balance);
                    System.out.println("Back (b)");
                    char h = input.next().charAt(0);
                    if (h == 'b'){
                        break;
                    }
                    
                
                    }
                }
                else if(d == 'b'){
                    while(true){
                    System.out.println("Name");
                    String name = input.next();
                    System.out.println("Iban");
                    int iban = input.nextInt();
                    System.out.println("Sent to " + name);
                    System.out.println("his iban " + iban);
                    System.out.println("Back (b)");
                    char h = input.next().charAt(0);
                    if (h == 'b'){
                    break;
                }


                    }
                }
                else if (d == 'q'){
                    break;
                }
        }
            }else {
                System.out.println("Wrong pass");
            }
        
    
        System.out.println("Program terminated.");
        input.close();
    }
}