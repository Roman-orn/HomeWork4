public class Main {

    public static void main(String[] args){

        getSalesInformation("smartphone", 500.55, 15, 7);

        getSalesInformation("laptop", 999.85, 9, 8);

    }

    public static void getSalesInformation(String product, double price, int quantityOfGoods, int numberOfDays) {
        System.out.println("Product: " + product + ",");
        System.out.printf("total sales for %d days is EUR %.2f,%n", numberOfDays, price * quantityOfGoods);
        System.out.printf("sales by day is EUR %.2f.%n", (price * quantityOfGoods) / numberOfDays);
        System.out.println("---------------------------------------");
    }
}
