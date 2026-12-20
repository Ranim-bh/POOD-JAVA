public class FabriqueMac implements FabriqueUI {
    public Bouton creerBouton() {
        return new BoutonMac();
    }

    public ChampTexte creerChamp() {
        return new ChampMac();
    }
}
