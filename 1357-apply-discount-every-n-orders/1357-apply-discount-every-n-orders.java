class Cashier {
    private int n, discount, count;
    private Map<Integer, Integer> pMap;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.count = 0;

        pMap = new HashMap<>();

        for (int i = 0; i < products.length; i++) {
            pMap.put(products[i], prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {
        double bill = 0;

        for (int i = 0; i < product.length; i++) {
            bill += (double) pMap.get(product[i]) * amount[i];
        }

        count++;

        if (count % n == 0) {
            bill *= (100.0 - discount) / 100.0;
        }

        return bill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */