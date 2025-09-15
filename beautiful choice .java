//write a java program to print a beautiful choice menu.
import java.util.Scanner;
class beautifulchoice  {
    public void main(String[]args)
    {
        int price;
        System.out.println("WELCOME TO MY SHOP");
        System.out.println("menu is ---- ");
        System.out.println("1:cofee");
        System.out.println("2:tea");
        System.out.println("3:juice");
        System.out.println("4:only water");
        Scanner scanner = new Scanner(System.in);
        System.out.println("please enter your choice what you want to take");
        int choice = scanner.nextInt();
        System.out.println("enter the quantity also");
        int quantity = scanner.nextInt();       
        scanner.close();
        switch(choice)
        {
            case 1: price =20;
                    break;
            case 2: price = 10;
                    break;
            case 3: price = 50;
                    break;
            case 4: price =15;
                    break;
            default: price =0;
        }
        {
            int charge = price*quantity;
            System.out.println("your total amount is :" +charge);
            System.out.println("thank you for visiting ");
        }
 }
    
}
