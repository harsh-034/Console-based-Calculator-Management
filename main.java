import java.util.*;
class main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
       int choice = 0;
        do{
            
            int a = 0;
            int b = 0;
            int c = 0;
            
            System.out.println("=====Calculator=========");
            System.out.println("1. Sum");
            System.out.println("2. Multiply ");
            System.out.println("3. Divide ");
            System.out.println("4. Square ");
            System.out.println("5. Exit");
            System.out.println("Enter your choice  : ");
             choice  = sc.nextInt();
             if(choice  == 1 || choice  == 2 || choice  == 3){
            System.out.println("Enter the first number : ");
             a = sc.nextInt();
            System.out.println("Enter ther second Number :");
             b = sc.nextInt();
             }else{
                if(choice  == 4){
                    System.out.println("Enter a number : ");
                    c = sc.nextInt();
                }
             }

             switch(choice ){
                case 1 : SumTwoNumber.sum(a, b);
                break;
                case 2 : MultipleTwoNumber.prodect(a,b);
                break;
                case 3 : divide.div(a, b);
                break;
                case 4 : Sequre.sqt(c);
                break;
                case 5 :System.out.println("thanks for visiting.........");
                break;
                default : System.out.println("plz right number enter...........");
             }
             System.out.println("============================================");
             if(choice != 5){
             System.out.println("Do you want to continue?");
             System.out.println("1. Yes");
             System.out.println("2. NO");
             System.out.println("Enter your choice : ");
            int  stop = sc.nextInt();
             if(stop ==  2){
                System.out.println("thanks for visiting.........");
                choice = 5;
             }
            }
                    
        }while( choice  != 5);
    }
}