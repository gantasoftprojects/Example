public class OperatorsExample {
    public static void main(String args[]){
         double laptop=80000.00;
         double mobile=60000.00;
         double keyboard=999.00;
         double discountPrice=(laptop*20)/100;
        System.out.println("discountPrice :: "+discountPrice);
        System.out.println("Offer Price :: "+(laptop-discountPrice));

        System.out.println(laptop+mobile+keyboard);

    }
}
