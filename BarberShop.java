public enum BarberShop {

    BLUE_LIGHT(1),
    GENTLE_MAN(2),
    BARBER99(3),
    FIRST_IMPRESSION(4);


    private int shopNo;

    BarberShop(int shopNo) {
        this.shopNo = shopNo;
    }

    public int getShopNo() {
        return shopNo;
    }
}
