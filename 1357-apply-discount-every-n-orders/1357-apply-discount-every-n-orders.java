class Cashier {
    int n,discount,customer;
    Map <Integer,Integer> price= new HashMap();
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n=n;
        this.discount=discount;
        for(int i=0;i<prices.length;i++)
            price.put(products[i],prices[i]);
    }
    
    public double getBill(int[] product, int[] amount) {
        customer++;
        long bil=0;
        for(int i=0;i<product.length;i++){
            bil+=amount[i]*price.get(product[i]);
        }
        if(customer%n==0){
            return bil*(100-discount)/100.0;
        }
        return bil;

    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */