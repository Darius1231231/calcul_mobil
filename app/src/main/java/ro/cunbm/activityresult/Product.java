package ro.cunbm.activityresult;

import java.io.Serializable;

public class Product implements Serializable {
    private final int image;
    private final String name;
    private final double price;
    private final String details;

    public Product(int image, String name, double price, String details) {
        this.image = image;
        this.name = name;
        this.price = price;
        this.details = details;
    }

    public int getImage() {
        return image;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public String getDetails() {
        return details;
    }
}
