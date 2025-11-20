package produit;

public class Additif
{
    private String libelle;

    public Additif(String libelle) {
        this.libelle = libelle;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    @Override
    public String toString() {
        return "Additif{" +
                "libelle='" + libelle + '\'' +
                '}';
    }
}
