package produit;

import java.util.ArrayList;

public class Produit implements Comparable<Produit>
{
    private Marque marque;
    private Categorie categorie;
    private String scoreNutritionnel;
    private double energie100g;
    private double graisse100g;
    private double sucres100g;
    private double fibres100g;
    private double proteines100g;
    private double sel100g;
    private double vitA100g;
    private double vitD100g;
    private double vitE100g;
    private double vitK100g;
    private double vitC100g;
    private double vitB1100g;
    private double vitB2100g;
    private double vitPP100g;
    private double vitB6100g;
    private double vitB9100g;
    private double vitB12100g;
    private double calcium100g;
    private double magnesium100g;
    private double iron100g;
    private double fer100g;
    private double betaCarotene100g;
    ArrayList<Ingredient> listeIngredient;
    ArrayList<Additif> listeAdditifs;
    ArrayList<Allergene> listeAllergenes;

    public Produit(Marque marque, Categorie categorie, String scoreNutritionnel, double energie100g, double graisse100g, double sucres100g, double fibres100g, double proteines100g, double sel100g, double vitA100g, double vitD100g, double vitE100g, double vitK100g, double vitC100g, double vitB1100g, double vitB2100g, double vitPP100g, double vitB6100g, double vitB9100g, double vitB12100g, double calcium100g, double magnesium100g, double iron100g, double fer100g, double betaCarotene100g, ArrayList<Ingredient> listeIngredient, ArrayList<Additif> listeAdditifs, ArrayList<Allergene> listeAllergenes) {
        this.marque = marque;
        this.categorie = categorie;
        this.scoreNutritionnel = scoreNutritionnel;
        this.energie100g = energie100g;
        this.graisse100g = graisse100g;
        this.sucres100g = sucres100g;
        this.fibres100g = fibres100g;
        this.proteines100g = proteines100g;
        this.sel100g = sel100g;
        this.vitA100g = vitA100g;
        this.vitD100g = vitD100g;
        this.vitE100g = vitE100g;
        this.vitK100g = vitK100g;
        this.vitC100g = vitC100g;
        this.vitB1100g = vitB1100g;
        this.vitB2100g = vitB2100g;
        this.vitPP100g = vitPP100g;
        this.vitB6100g = vitB6100g;
        this.vitB9100g = vitB9100g;
        this.vitB12100g = vitB12100g;
        this.calcium100g = calcium100g;
        this.magnesium100g = magnesium100g;
        this.iron100g = iron100g;
        this.fer100g = fer100g;
        this.betaCarotene100g = betaCarotene100g;
        this.listeIngredient = listeIngredient;
        this.listeAdditifs = listeAdditifs;
        this.listeAllergenes = listeAllergenes;
    }

    @Override
    public String toString() {
        return "Produit{" +
                "marque=" + marque +
                ", categorie=" + categorie +
                ", scoreNutritionnel='" + scoreNutritionnel + '\'' +
                ", energie100g=" + energie100g +
                ", graisse100g=" + graisse100g +
                ", sucres100g=" + sucres100g +
                ", fibres100g=" + fibres100g +
                ", proteines100g=" + proteines100g +
                ", sel100g=" + sel100g +
                ", vitA100g=" + vitA100g +
                ", vitD100g=" + vitD100g +
                ", vitE100g=" + vitE100g +
                ", vitK100g=" + vitK100g +
                ", vitC100g=" + vitC100g +
                ", vitB1100g=" + vitB1100g +
                ", vitB2100g=" + vitB2100g +
                ", vitPP100g=" + vitPP100g +
                ", vitB6100g=" + vitB6100g +
                ", vitB9100g=" + vitB9100g +
                ", vitB12100g=" + vitB12100g +
                ", calcium100g=" + calcium100g +
                ", magnesium100g=" + magnesium100g +
                ", iron100g=" + iron100g +
                ", fer100g=" + fer100g +
                ", betaCarotene100g=" + betaCarotene100g +
                ", listeIngredient=" + listeIngredient +
                ", listeAdditifs=" + listeAdditifs +
                ", listeAllergenes=" + listeAllergenes +
                '}';
    }

    public Marque getMarque() {
        return marque;
    }

    public void setMarque(Marque marque) {
        this.marque = marque;
    }

    public Categorie getCategorie() {
        return categorie;
    }

    public void setCategorie(Categorie categorie) {
        this.categorie = categorie;
    }

    public String getScoreNutritionnel() {
        return scoreNutritionnel;
    }

    public void setScoreNutritionnel(String scoreNutritionnel) {
        this.scoreNutritionnel = scoreNutritionnel;
    }

    public double getEnergie100g() {
        return energie100g;
    }

    public void setEnergie100g(double energie100g) {
        this.energie100g = energie100g;
    }

    public double getGraisse100g() {
        return graisse100g;
    }

    public void setGraisse100g(double graisse100g) {
        this.graisse100g = graisse100g;
    }

    public double getSucres100g() {
        return sucres100g;
    }

    public void setSucres100g(double sucres100g) {
        this.sucres100g = sucres100g;
    }

    public double getFibres100g() {
        return fibres100g;
    }

    public void setFibres100g(double fibres100g) {
        this.fibres100g = fibres100g;
    }

    public double getProteines100g() {
        return proteines100g;
    }

    public void setProteines100g(double proteines100g) {
        this.proteines100g = proteines100g;
    }

    public double getSel100g() {
        return sel100g;
    }

    public void setSel100g(double sel100g) {
        this.sel100g = sel100g;
    }

    public double getVitA100g() {
        return vitA100g;
    }

    public void setVitA100g(double vitA100g) {
        this.vitA100g = vitA100g;
    }

    public double getVitD100g() {
        return vitD100g;
    }

    public void setVitD100g(double vitD100g) {
        this.vitD100g = vitD100g;
    }

    public double getVitE100g() {
        return vitE100g;
    }

    public void setVitE100g(double vitE100g) {
        this.vitE100g = vitE100g;
    }

    public double getVitK100g() {
        return vitK100g;
    }

    public void setVitK100g(double vitK100g) {
        this.vitK100g = vitK100g;
    }

    public double getVitC100g() {
        return vitC100g;
    }

    public void setVitC100g(double vitC100g) {
        this.vitC100g = vitC100g;
    }

    public double getVitB1100g() {
        return vitB1100g;
    }

    public void setVitB1100g(double vitB1100g) {
        this.vitB1100g = vitB1100g;
    }

    public double getVitB2100g() {
        return vitB2100g;
    }

    public void setVitB2100g(double vitB2100g) {
        this.vitB2100g = vitB2100g;
    }

    public double getVitPP100g() {
        return vitPP100g;
    }

    public void setVitPP100g(double vitPP100g) {
        this.vitPP100g = vitPP100g;
    }

    public double getVitB6100g() {
        return vitB6100g;
    }

    public void setVitB6100g(double vitB6100g) {
        this.vitB6100g = vitB6100g;
    }

    public double getVitB9100g() {
        return vitB9100g;
    }

    public void setVitB9100g(double vitB9100g) {
        this.vitB9100g = vitB9100g;
    }

    public double getVitB12100g() {
        return vitB12100g;
    }

    public void setVitB12100g(double vitB12100g) {
        this.vitB12100g = vitB12100g;
    }

    public double getCalcium100g() {
        return calcium100g;
    }

    public void setCalcium100g(double calcium100g) {
        this.calcium100g = calcium100g;
    }

    public double getIron100g() {
        return iron100g;
    }

    public void setIron100g(double iron100g) {
        this.iron100g = iron100g;
    }

    public double getMagnesium100g() {
        return magnesium100g;
    }

    public void setMagnesium100g(double magnesium100g) {
        this.magnesium100g = magnesium100g;
    }

    public double getFer100g() {
        return fer100g;
    }

    public void setFer100g(double fer100g) {
        this.fer100g = fer100g;
    }

    public double getBetaCarotene100g() {
        return betaCarotene100g;
    }

    public void setBetaCarotene100g(double betaCarotene100g) {
        this.betaCarotene100g = betaCarotene100g;
    }

    public ArrayList<Ingredient> getListeIngredient() {
        return this.listeIngredient;
    }

    public void setListeIngredient(ArrayList<Ingredient> listeIngredient) {
        this.listeIngredient = listeIngredient;
    }

    public ArrayList<Additif> getListeAdditifs() {
        return this.listeAdditifs;
    }

    public void setListeAdditifs(ArrayList<Additif> listeAdditifs) {
        this.listeAdditifs = listeAdditifs;
    }

    public ArrayList<Allergene> getListeAllergenes() {
        return this.listeAllergenes;
    }

    public void setListeAllergenes(ArrayList<Allergene> listeAllergenes) {
        this.listeAllergenes = listeAllergenes;
    }

    public ArrayList<String> AfficherListeIngredient(ArrayList<Produit> listeproduit,int index)
    {
        ArrayList<String> listePrete = new ArrayList<>();
        String Ingredient = "";
        for (int j = 0; j < listeproduit.get(index).getListeIngredient().size(); j++)
        {
            if(listeproduit.get(index).getListeIngredient().size() > 1)
            {
                Ingredient += (listeproduit.get(index).listeIngredient.get(j).getLibelle() + "   ");
            }
            else
            {
                Ingredient += (listeproduit.get(index).listeIngredient.get(j).getLibelle());
            }
        }
        listePrete.add(Ingredient);
        return listePrete;
    }

    public ArrayList<String> AfficherListeAdditif(ArrayList<Produit> listeproduit,int index)
    {
        ArrayList<String> listePrete = new ArrayList<>();
        String Additif = "";
        for (int j = 0; j < listeproduit.get(index).getListeAdditifs().size(); j++)
        {
            if (listeproduit.get(index).getListeAdditifs().size() > 1)
            {
                Additif += (listeproduit.get(index).listeAdditifs.get(j).getLibelle() + "   ");

            }
            else
            {
                Additif += (listeproduit.get(index).listeAdditifs.get(j).getLibelle());
            }
        }
        listePrete.add(Additif);
        return listePrete;
    }

    public ArrayList<String> AfficherListeAllergene(ArrayList<Produit> listeproduit,int index)
    {
        ArrayList<String> listePrete = new ArrayList<>();
        String Allergene = "";
        for (int j = 0; j < listeproduit.get(index).getListeAllergenes().size(); j++)
        {
            if (listeproduit.get(index).getListeAllergenes().size() > 1)
            {
                Allergene += (listeproduit.get(index).listeAllergenes.get(j).getLibelle() + "   ");

            }
            else
            {
                Allergene += (listeproduit.get(index).listeAllergenes.get(j).getLibelle());
            }
        }
        listePrete.add(Allergene);
        return listePrete;
    }




    @Override
    public int compareTo(Produit o)
    {
        return getScoreNutritionnel().compareTo(o.scoreNutritionnel);
    }
}
