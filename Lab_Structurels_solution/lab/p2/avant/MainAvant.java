public class MainAvant {
    public static void main(String[] args) {
        Message m1 = new MessageSimple("Reunion a 14h");
        Message m2 = new MessageHorodate("Reunion a 14h");
        Message m3 = new MessageSigne("Reunion a 14h");
        Message m4 = new MessageHorodateEtSigne("Reunion a 14h");

        System.out.println(m1.texte());
        System.out.println(m2.texte());
        System.out.println(m3.texte());
        System.out.println(m4.texte());
    }
}
