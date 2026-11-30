class Cashier {

    static HashMap<Integer,Integer>map = new HashMap<>();
    double discount = 0;
    int n = 0, customerCount = 0; 

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = (( 100.0 - discount) / 100.0);

        for(int i=0; i<products.length; i++){
            map.put(products[i], prices[i]);
        }
        
    }
    
    public double getBill(int[] product, int[] amount) {
        customerCount++;

        int bill = 0;
        for(int j=0; j<product.length; j++){
            bill += amount[j] * map.get(product[j]);
        }

        //discount apply condition
        if(customerCount == n){
            customerCount = 0;
            return (bill * discount);
        }

        return bill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */