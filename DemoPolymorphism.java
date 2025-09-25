public class DemoPolymorphism {
    public static void main(String[] args) {
        // Polymorphism: referensi superclass, objek subclass
        BangunRuang b1 = new Balok(5, 3, 2);
        BangunRuang b2 = new Kubus(4);

        System.out.println("=== Balok ===");
        System.out.println("Volume Balok         : " + b1.volume());
        System.out.println("Luas Permukaan Balok : " + b1.luasPermukaan());

        System.out.println("\n=== Kubus ===");
        System.out.println("Volume Kubus         : " + b2.volume());
        System.out.println("Luas Permukaan Kubus : " + b2.luasPermukaan());
    }
}
