import java.util.Scanner;
class calculator{
    public static void main(String[] args){
        Scanner in=new Scanner(System.in);

            int ans=0;
        while(true){

            System.out.print("Enter the operator: ");

            char op=in.next().trim().charAt(0);
            System.out.println();

            if(op=='+' || op=='-' || op=='*' || op=='/' || op=='%'){
                
             System.out.print("Enter the number 1: ");
             int num1=in.nextInt();
             System.out.print("Enter the number 2: ");
             int num2=in.nextInt();

             System.out.println();

             if(op=='+'){
                ans=num1+num2;
             }
             if(op=='-'){
                ans=num1-num2;
             }
             if(op=='*'){
                ans=num1*num2;
             }
             if(op=='/'){
                if(num2 !=0){
                    ans=num1/num2;
                }
             }
             if(op=='%'){
                ans=num1%num2;
             }
             
            }
            else if(op=='x' || op=='X'){
                break;
            }
            else{
                System.out.println("Invalid opertion!!");
            }
             System.out.println(ans);
        }
    }
}