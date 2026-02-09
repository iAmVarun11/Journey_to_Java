package conditional;
import java.util.*;
public class ProfitLoss {
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.print("Enter the cost price : ");
        double cost= input.nextInt();
        System.out.print("Enter the selling price : ");
        double sell= input.nextInt();
        Profit_loss(cost,sell);
    }

    public static void Profit_loss(double cost,double sell) {
        if(sell>cost){
           double profit=sell-cost;
            System.out.println("Profit: "+profit);
        } else if (cost>sell) {
          double loss=cost-sell;
            System.out.println("Loss");
        }else{
            System.out.println("No Profit & No loss");
        }

    }
}
