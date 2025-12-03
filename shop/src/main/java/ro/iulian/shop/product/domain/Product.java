package ro.iulian.shop.product.domain;

public class Product {

    private Long id;
    private String name;
    private String description;
    private int priceInLei;

    public Product(Long id, String name, String description, int priceInLei) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.priceInLei = priceInLei;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public int getPriceInLei() {
        return priceInLei;
    }
}
