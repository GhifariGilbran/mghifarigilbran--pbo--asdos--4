public class Kubus extends BangunRuang {
    private double sisi;

    public Kubus(double s) {
        this.sisi = s;
    }

    @Override
    public double volume() {
        return sisi * sisi * sisi;
    }

    @Override
    public double luasPermukaan() {
        return 6 * sisi * sisi;
    }
}
