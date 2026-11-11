public class ConfigurationMediatheque {
    // final : les valeurs sont fixees a la creation et ne changent plus
    private final int dureeEmpruntJours;
    private final int nbMaxEmprunts;

    // Constructeur PUBLIC : plus de Holder, plus de getInstance(), plus de setters
    public ConfigurationMediatheque(int dureeEmpruntJours, int nbMaxEmprunts) {
        this.dureeEmpruntJours = dureeEmpruntJours;
        this.nbMaxEmprunts = nbMaxEmprunts;
    }

    public int getDureeEmpruntJours() { return dureeEmpruntJours; }
    public int getNbMaxEmprunts() { return nbMaxEmprunts; }
}
