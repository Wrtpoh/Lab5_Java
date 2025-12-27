public class Shop {

    private String firm;
    private String street;
    private int fat;
    private int price;

    public Shop(String firm, String street, int fat, int price) {
        this.firm = firm;
        this.street = street;
        this.fat = fat;
        this.price = price;
    }

    public int getFat() {
        return fat;
    }

    public int getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return firm + " " + street + " " + fat + " " + price;
    }
}
