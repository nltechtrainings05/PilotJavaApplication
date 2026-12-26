package enums;

public enum Laptop {
    MacBook(2000), Dell(1200), Lenovo;

    private int price;

    private Laptop(){
        price = 500;
    }

    private Laptop(int price){
        this.price = price;
    }

    public int getPrice() {
        return price;
    }

    public int setPrice(int price) {
        return this.price = price;
    }


}
