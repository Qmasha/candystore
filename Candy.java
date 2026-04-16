package qmasha.almansoori.adu.ac.ae.com.candystore1099816;
public class Candy {
    private float price;
    String name;
    int id;

    public Candy(int id, String name, float price) {
        setId(id);
        setName(name);
        setPrice(price);
    }

    public float getPrice() {
        return price;
    }

    public void setPrice(float price) {
        if (price > 0)
            this.price = price;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id > 0)
            this.id = id;
    }

    @Override
    public String toString() {
        return "--------------------------\n" +
                " CANDY NO (#" + id + ")\n" +
                "--------------------------\n" +
                " Name:  " + name + "\n" +
                " Price: " + price + "\n" +
                "-------------------------";
    }
}
