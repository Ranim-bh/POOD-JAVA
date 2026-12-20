public class MainApres {
    public static void main(String[] args) {
        Message m1 = new MessageSimple("Reunion a 14h");
        Message m2 = new Horodatage(new MessageSimple("Reunion a 14h"));
        Message m3 = new Signature(new MessageSimple("Reunion a 14h"));
        Message m4 = new Signature(new Horodatage(new MessageSimple("Reunion a 14h")));
        Message m5 = new Majuscules(new Signature(new Horodatage(new MessageSimple("Reunion a 14h"))));

        System.out.println(m1.texte());
        System.out.println(m2.texte());
        System.out.println(m3.texte());
        System.out.println(m4.texte());
        System.out.println(m5.texte());
    }
}
