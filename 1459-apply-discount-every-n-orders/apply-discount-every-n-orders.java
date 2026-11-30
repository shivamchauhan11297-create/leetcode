class Cashier {

    private int n;
    private int discount;
    private int[] products;
    private int[] prices;
    private int count;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.products = products;
        this.prices = prices;
        this.count = 0;
    }

    public double getBill(int[] product, int[] amount) {

        count++;

        double bill = 0.0;

        for (int i = 0; i < product.length; i++) {

            int productId = product[i];
            int quantity = amount[i];

            // Find price of this product
            for (int j = 0; j < products.length; j++) {

                if (products[j] == productId) {
                    bill += (double) quantity * prices[j];
                    break;
                }
            }
        }

        // Apply discount every nth customer
        if (count % n == 0) {
            bill = bill * (100 - discount) / 100.0;
        }

        return bill;
    }
}