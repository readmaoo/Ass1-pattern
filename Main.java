public class Main {
    public static void main(String[] args) {
        Director director = new Director();
        CreateComp builder = new CreateComp();
        director.DefPC(builder);
        Comp comp = builder.GetComp();
        System.out.println(comp);
    }
}