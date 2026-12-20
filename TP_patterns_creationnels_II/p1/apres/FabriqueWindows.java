public class FabriqueWindows implements FabriqueUI {
    public Bouton creerBouton() {
        return new BoutonWindows();
    }

    public ChampTexte creerChamp() {
        return new ChampWindows();
    }
}
