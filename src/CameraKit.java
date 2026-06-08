public class CameraKit extends Equipment {
    private final int lensCount;
    private final boolean hasTripod;

    public CameraKit(String id, String name, double baseDailyPrice, int lensCount, boolean hasTripod) {
        super(id, name, baseDailyPrice);
        this.lensCount = lensCount;
        this.hasTripod = hasTripod;
    }

    @Override
    public double calculateDailyPrice() {
        double price = getBaseDailyPrice();
        price += 10 * lensCount;
        if (hasTripod) {
            price += 15;
        }
        return price;
    }

    @Override
    public String getDetails() {
        return lensCount + " lenses, tripod: " + (hasTripod ? "YES" : "NO");
    }
}
