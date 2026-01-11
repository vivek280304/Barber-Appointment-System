public enum Services {

    HAIRCUT(100),
    BEARD(60),
    FACIAL(300),
    HAIR_BEARD(160);

    private final int price;

    Services(int price) {
        this.price = price;
    }

    public int getPrice() {
        return price;
    }
}
