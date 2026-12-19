public class Main {

    public static void main(String[] args){
        Product[] products = new Product[5];

        products[0] = new Product();
        products[0].setName("Iphone 17");
        products[0].setCategory("Gadgets");
        products[0].setPrice(360000.0);

        products[1] = new Product("Office Table", "Workspace", 55000.0);

        products[2] = new Product();
        products[2].setName("Pen");
        products[2].setCategory("Study Supplies");
        products[2].setPrice(100.0);

        products[3] = new Product("Wireless Mouse","Peripherals",10500.0);
        products[4] = new Product("Wallet","Personal Items",5000.0);

        for (int i = 0; i < products.length; i++){
            System.out.println(products[i]);
        }
    }
}
