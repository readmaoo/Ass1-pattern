public class CreateComp implements Builder {
private String VideoCard;
private String CPU;
private String RAM;
private String Pamyat;
@Override
public void setVideoCard(String VideoCard) {
    this.VideoCard = VideoCard;
}
@Override
public void setCPU(String CPU) {
    this.CPU = CPU;
}
@Override
public void setRAM(String RAM) {
    this.RAM = RAM;
}
@Override
public void setPamyat(String Pamyat) {
    this.Pamyat = Pamyat;
}
public Comp GetComp() {
    return new Comp(VideoCard,CPU,RAM,Pamyat);
}
}
