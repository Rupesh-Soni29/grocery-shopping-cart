import java.util.Scanner;
public class ShoppingCart 
{
    static int amount=0;
    static int val;
    static String items[]= {"Milk", "Bread", "Eggs", "Cheese", "Butter", "Yogurt", "Juice", "Cereal", "Pasta", "Rice", "Biscuits", "Chocolate", "Coffee", "Tea", "Sugar", "Salt", "Pepper", "Oil", "Vinegar", "Sauce"};
    static int price[]= {25, 30, 15, 50, 40, 35, 45, 60, 70, 80, 20, 100, 120, 85, 90, 95, 110, 130, 140, 150};
    static int stock[]= {100, 200, 150, 80, 60, 90, 70, 50, 40, 30, 120, 110, 130, 140, 160, 170, 180, 190, 200, 210};

     //billingSystem bill = new billingSystem();

    public static int getitem(String name)
    {
        for(int i=0;i<items.length;i++)
        {
           if(items[i].equalsIgnoreCase(name))
            {
                return i;
            } 
        }
        return -1;
    }

    public static void avgprice()
    {
        int sum=0;
        for(int i:price)
        {
            sum=sum+i;
        }
        int avg=sum/price.length;
        System.out.println(avg);
    }

    public static int availableitem(String name, int quant)
    {
            int i = getitem(name);
            if(i!=-1)
            {
                if(stock[i]>=quant)
                {
                    return totalBill(i, quant);
                }
                else
                {
                    System.out.println("Item you Entered is currently Out Of Stock !");
                    return -1;
                }
            }
            else
            {
                System.out.println("This Item is not in the Inventory");
            }
            return -1;
    }

    public static int maxprice(int value, int i)
    {
            if(price[i]<=value)
            {
                return (i);
            }
        return -1;
    }

   public static int totalBill(int i, int quant)
   {
        amount+=(price[i]*quant);
        stock[i]= stock[i]-quant;
        return amount;
   }

   public static void finalBill()
   {
        if(val!=-1)
        {
            System.out.println("\nYour Total Final Bill is: " + val);

            if(val>1000)
                {
                    System.out.println("\nAfter Applying 10% Discount the amount is : " + (val - (10*val)/100));
                }
        }
        else
        {
            System.out.println("\nYour cart is empty. Thank You for Shopping with us !");
        }
   }

   public static void main(String[] args)
   {
    
    Scanner sc = new Scanner(System.in);
    
    String finalinput="No";
        while(!finalinput.equalsIgnoreCase("Yes"))
        {

            System.out.println("The average item price is: ");
            avgprice();

            System.out.println("Enter the maximum amount of Shopping");
            int value = sc.nextInt();

            System.out.println("\nItems under your budget are: \n");
            for(int i=0;i<items.length;i++)
            {
                int index=maxprice(value, i);
                if(index!=-1)
                {
                System.out.printf("%-10s %-8d Stock:%d%n",items[i],price[i],stock[i]);
                }
            }

            while(true)
                {
                    System.out.println("\nPlease enter the Item Name: ");
                    sc.nextLine();
                    String name=sc.nextLine().trim();
                    System.out.println("Please enter the Quantity: ");
                    int quant= sc.nextInt();

                    val=availableitem(name, quant);
                    if(val!=-1)
                    {
                        System.out.println("\nYour total bill is: " + val + "\n");
                    }

                    System.out.println("Enter Complete if you don't want to add more items Otherwise Enter Continue");
                    sc.nextLine();
                    String input= sc.nextLine();
                    if(input.equalsIgnoreCase("Complete"))
                    {
                        break;
                    }
                System.out.println("\nAvailable Stock of Items :\n");
                for(int i=0;i<items.length;i++)
                {
                    int index=maxprice(value, i);
                    if(index!=-1)
                    {
                System.out.printf("%-10s %-8d Stock:%d%n",items[i],price[i],stock[i]);
                    }
                }
                }

            finalBill();
            amount=0;

            System.out.println("\nDo you want to end Shopping? (if yes then type Exit otherwise type No)");
            finalinput= sc.nextLine();
            if(finalinput.equalsIgnoreCase("Exit"))
            {
                finalinput="Yes";
                System.out.println("\nThank You For Shopping With Us");
            }
        }
        sc.close();
    }
}