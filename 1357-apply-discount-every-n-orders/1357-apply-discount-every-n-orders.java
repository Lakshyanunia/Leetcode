class Cashier {
    int n,discount,customers=0;
    Map<Integer, Integer> priceMap;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.priceMap = new HashMap<>(products.length * 2);
        for (int i = 0; i < products.length; i++) {
            priceMap.put(products[i], prices[i]);
        }
    }
    public double getBill(int[] product, int[] amount) {
        customers++;
        long bill=0;
        for (int i = 0; i < product.length; i++) {
            bill += (long) priceMap.get(product[i]) * amount[i];
        }
        if(customers%n==0){
            return bill*(100-discount)/100.0;
        }
        return bill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */