public class text {
    public static void main(String[] args) {
        Xedap xd=new Xedap("Xe dap", new Hangsx("ANC", "Viet Nam"));

        Hangsx hang1=new Hangsx("ABC", "My");
        MayBay plane=new MayBay("May bay", hang1, "ghs");

        System.out.println(xd.layvantoc());
        System.out.println(plane.layvantoc());
        plane.catcanh();
    }
}
