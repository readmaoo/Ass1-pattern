public class Comp {
    private final String VideoCard;
    private final String CPU;
    private final String RAM;
    private final String Pamyat;
    public Comp(String VideoCard, String CPU, String RAM, String Pamyat) {
        this.VideoCard = VideoCard;
        this.CPU = CPU;
        this.RAM = RAM;
        this.Pamyat = Pamyat;
    }
    public String toString() {
        return "Your characteristics:" + VideoCard + "," + CPU + "," + RAM + "," + Pamyat;
    }
}
