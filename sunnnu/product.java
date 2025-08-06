public class product {
    private int id;
    private String name;
    private double price;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        
        return name;
    }

    public void setName(String name) {
        if (name != null) {
            this.name = name;
        }
    }

    public double getPrice() {

        return price;

    }

    public void setPrice(double price) {
        if (price > 0) {
            this.price = price;
        }
    }

    public static void main(String[] args) {

        product ob = new product();
        ob.setId(7);
        System.out.println(ob.getId());
        ob.setName("");
        System.out.println(ob.getName());
        ob.setPrice(-2);
        System.out.println(ob.getPrice());

    }
}
