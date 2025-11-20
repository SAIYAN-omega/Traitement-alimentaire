package essaie;

import produit.*;
import stock.Stock;

import java.nio.file.Files;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Application_Backend extends Stock
{
    public Application_Backend()
    {
        super(new ArrayList<>());
    }

    public void lancerApplication() throws IOException
    {
        Path path = Paths.get("D:/open-food-facts.csv");
        List<String> lines = lectureFichier(path);
        ArrayList<Produit> produit = remplirDataBaseStock(lines);
        Stock stok = new Stock(produit);
        menu();
        int valeur = saisieUtilisateurPourMenu();
        traiterValeurUtilisateur(valeur,stok.getListeProduit());

    }

    public int saisieUtilisateurPourMenu()
    {
        Scanner saisie = new Scanner(System.in);
        int valeur = saisie.nextInt();
        valeur = verification(valeur);
        return valeur;
    }
    public int verification(int valeur)
    {
        int valeurVerifier = valeur;
        if (valeurVerifier < 1 || valeurVerifier > 5)
        {
            valeurVerifier = saisieUtilisateurPourMenu();
        }
        return valeurVerifier;
    }

    public String saisieUtilisateurPourMarque()
    {
        Scanner saisie = new Scanner(System.in);
        String valeur = saisie.nextLine();
        //valeur = verificationPourMarque(valeur);
        return valeur;
    }

    public String verificationPourMarque(String valeur)
    {
        String valeurVerifier = valeur;
        if (Integer.parseInt(valeur) > 0 || Integer.parseInt(valeur) < 0)
        {
            valeurVerifier = saisieUtilisateurPourMarque();
        }
        return valeurVerifier;
    }



    public void menu()
    {
        System.out.println("Bienvenue dans l'application Open Food Facts");
        System.out.println("choisisser le mode : ");
        System.out.println("1. rechercher les meilleurs produits pour une Marque donnée");
        System.out.println("2. rechercher les meilleurs produits pour une Catégorie donnée");
        System.out.println("3. rechercher les meilleurs produits par Marque et par Catégorie");
        System.out.println("4. afficher les allergènes les plus courants avec le nb de produits dans lesquels ils apparaissent");
        System.out.println("5. afficher les additifs les plus courants avec le nb de produits dans lesquels ils apparaissent");
        System.out.println("Votre choix :");
    }

    public void traiterValeurUtilisateur(int choix,ArrayList<Produit> listeProduit) throws IOException
    {
        switch (choix)
        {
            case 1:
                menu1();
                String marque = saisieUtilisateurPourMarque();
                rechercherMeilleurProduitPourMarque(marque,listeProduit);
                break;
            case 2:
                menu2();
                String categorie = saisieUtilisateurPourMarque();
                rechercherMeilleurProduitPourCategorie(categorie,listeProduit);
                break;
            case 3:
                menu3();
                marque = saisieUtilisateurPourMarque();
                categorie = saisieUtilisateurPourMarque();
                rechercherMeilleurProduitPourCategorieEtMarque(categorie,marque,listeProduit);

                break;
        }
    }

    public void menu1()
    {
        System.out.println("Entre le nom de la marque du produit");
        System.out.print("Marque du produit : ");
    }

    public void menu2()
    {
        System.out.println("Entre la categorie du produit");
        System.out.print("categorie du produit : ");
    }

    public void menu3()
    {
        System.out.println("Entre la marque et la categorie du produit");
        System.out.print("Marque du produit : ");
        System.out.print("categorie du produit : ");
    }




    public List<String> lectureFichier(Path chemeinFichier) throws IOException
    {
        List<String> fichierLu = Files.readAllLines(chemeinFichier);
        return fichierLu;
    }

    public ArrayList<Produit> remplirDataBaseStock(List<String> fichierlu)
    {
        ArrayList<Produit> produit = new ArrayList<>();
        String[] tokkens = {};
        ArrayList<String> listeIngredientDuProduit = new ArrayList<>();
        ArrayList<String> listeAdditifDuProduit = new ArrayList<>();
        ArrayList<String> listeAllergeneDuProduit = new ArrayList<>();
        String[] tokkenIngredient = {};
        String[] tokkenAdditif = {};
        String[] tokkenAllergene = {};

        for (int i = 0; i < 7000; i++)
        {
            ArrayList<Ingredient> listeIngredient = new ArrayList<>();
            ArrayList<Additif> listeAdditif = new ArrayList<>();
            ArrayList<Allergene> listeAllergene = new ArrayList<>();
            Marque marque = new Marque("");
            Categorie categorie = new Categorie("");
            tokkens = fichierlu.get(i + 1).split("\\|");
            listeIngredientDuProduit.add(tokkens[4]);
            listeAdditifDuProduit.add(tokkens[tokkens.length - 1]);
            listeAllergeneDuProduit.add(tokkens[tokkens.length - 2]);
            tokkenIngredient = listeIngredientDuProduit.get(i).split(",");
            tokkenAllergene = listeAllergeneDuProduit.get(i).split(",");
            tokkenAdditif = listeAdditifDuProduit.get(i).split(",");
            marque.setNom(tokkens[1].replaceAll(","," - "));
            categorie.setLibelle(tokkens[0]);
            for (int j = 5; j < 27; j++)
            {
                if(tokkens[j] == "")
                {
                    tokkens[j] = "0.0";
                }
            }
            for (int j = 0; j < tokkenIngredient.length; j++)
            {
                listeIngredient.add(new Ingredient(tokkenIngredient[j]));
            }
            for (int j = 0; j < tokkenAllergene.length; j++) {
                listeAllergene.add(new Allergene(tokkenAllergene[j]));
            }
            for (int j = 0; j < tokkenAdditif.length; j++) {
                listeAdditif.add(new Additif(tokkenAdditif[j]));
            }
            produit.add(new Produit(marque, categorie, tokkens[3], Double.parseDouble(tokkens[5].replaceAll(",",".")), Double.parseDouble(tokkens[6].replaceAll(",",".")), Double.parseDouble(tokkens[7].replaceAll(",","."))
                    , Double.parseDouble(tokkens[8].replaceAll(",",".")), Double.parseDouble(tokkens[9].replaceAll(",",".")), Double.parseDouble(tokkens[10].replaceAll(",",".")), Double.parseDouble(tokkens[11].replaceAll(",",".")), Double.parseDouble(tokkens[12].replaceAll(",","."))
                    , Double.parseDouble(tokkens[13].replaceAll(",",".")), Double.parseDouble(tokkens[14].replaceAll(",",".")), Double.parseDouble(tokkens[15].replaceAll(",",".")), Double.parseDouble(tokkens[16].replaceAll(",",".")), Double.parseDouble(tokkens[17].replaceAll(",","."))
                    , Double.parseDouble(tokkens[18].replaceAll(",",".")), Double.parseDouble(tokkens[19].replaceAll(",",".")), Double.parseDouble(tokkens[20].replaceAll(",",".")), Double.parseDouble(tokkens[21].replaceAll(",",".")), Double.parseDouble(tokkens[22].replaceAll(",","."))
                    , Double.parseDouble(tokkens[23].replaceAll(",",".")), Double.parseDouble(tokkens[24].replaceAll(",",".")), Double.parseDouble(tokkens[25].replaceAll(",",".")), Double.parseDouble(tokkens[26].replaceAll(",",".")), listeIngredient, listeAdditif, listeAllergene));

        }
        return produit;
    }



    public void rechercherMeilleurProduitPourMarque(String marque,ArrayList<Produit> listeproduit) throws IOException
    {
        System.out.println(marque);
        ArrayList<Produit> listeDeRecherche = new ArrayList<>();
        ArrayList<String> listeTrier = new ArrayList<>();
        Path path = Paths.get("D:/rechercheMarque.csv");
        for (int i = 0; i < listeproduit.size(); i++)
        {
            //System.out.println(listeproduit.get(i).getMarque().getNom());
            if(listeproduit.get(i).getMarque().getNom().startsWith(marque))
            {
                listeDeRecherche.add(listeproduit.get(i));
            }
        }
        Collections.sort(listeDeRecherche);
        listeTrier.add("categorie;marque;nutritionGradeFr;ingredients;energie100g;graisse100g;sucres100g;fibres100g;proteines100g;sel100g;vitA100g;vitD100g;vitE100g;vitK100g;vitC100g;vitB1100g;vitB2100g;vitPP100g;vitB6100g;vitB9100g;vitB12100g;calcium100g;magnesium100g;iron100g;fer100g;betaCarotene100g;presenceHuilePalme;allergenes;additifs;");

        for (int i = 0; i < listeDeRecherche.size(); i++)
        {
            listeTrier.add(
                    listeDeRecherche.get(i).getCategorie().getLibelle() + ";" +
                            listeDeRecherche.get(i).getMarque().getNom() + ";" +
                            listeDeRecherche.get(i).getScoreNutritionnel() + ";" +
                            listeDeRecherche.get(i).AfficherListeIngredient(listeDeRecherche, i) + ";" +
                            listeDeRecherche.get(i).getEnergie100g() + ";" +
                            listeDeRecherche.get(i).getGraisse100g() + ";" +
                            listeDeRecherche.get(i).getSucres100g() + ";" +
                            listeDeRecherche.get(i).getFibres100g() + ";" +
                            listeDeRecherche.get(i).getProteines100g() + ";" +
                            listeDeRecherche.get(i).getSel100g() + ";" +
                            listeDeRecherche.get(i).getVitA100g() + ";" +
                            listeDeRecherche.get(i).getVitD100g() + ";" +
                            listeDeRecherche.get(i).getVitE100g() + ";" +
                            listeDeRecherche.get(i).getVitK100g() + ";" +
                            listeDeRecherche.get(i).getVitC100g() + ";" +
                            listeDeRecherche.get(i).getVitB1100g() + ";" +
                            listeDeRecherche.get(i).getVitB2100g() + ";" +
                            listeDeRecherche.get(i).getVitPP100g() + ";" +
                            listeDeRecherche.get(i).getVitB6100g() + ";" +
                            listeDeRecherche.get(i).getVitB9100g() + ";" +
                            listeDeRecherche.get(i).getVitB12100g() + ";" +
                            listeDeRecherche.get(i).getCalcium100g() + ";" +
                            listeDeRecherche.get(i).getMagnesium100g() + ";" +
                            listeDeRecherche.get(i).getIron100g() + ";" +
                            listeDeRecherche.get(i).getFer100g() + ";" +
                            listeDeRecherche.get(i).getBetaCarotene100g() + ";" +
                            listeDeRecherche.get(i).AfficherListeAllergene(listeDeRecherche,i) + ";" +
                            listeDeRecherche.get(i).AfficherListeAdditif(listeDeRecherche,i)
            );
        }
        Files.write(path,listeTrier);
    }

    public void rechercherMeilleurProduitPourCategorie(String categorie,ArrayList<Produit> listeproduit) throws IOException
    {
        System.out.println(categorie);
        ArrayList<Produit> listeDeRecherche = new ArrayList<>();
        ArrayList<String> listeTrier = new ArrayList<>();
        Path path = Paths.get("D:/rechercheCategorie.csv");
        for (int i = 0; i < listeproduit.size(); i++)
        {
            //System.out.println(listeproduit.get(i).getMarque().getNom());
            if(listeproduit.get(i).getCategorie().getLibelle().startsWith(categorie))
            {
                listeDeRecherche.add(listeproduit.get(i));
            }
        }
        Collections.sort(listeDeRecherche);
        listeTrier.add("categorie;marque;nutritionGradeFr;ingredients;energie100g;graisse100g;sucres100g;fibres100g;proteines100g;sel100g;vitA100g;vitD100g;vitE100g;vitK100g;vitC100g;vitB1100g;vitB2100g;vitPP100g;vitB6100g;vitB9100g;vitB12100g;calcium100g;magnesium100g;iron100g;fer100g;betaCarotene100g;allergenes;additifs;");

        for (int i = 0; i < listeDeRecherche.size(); i++)
        {
            listeTrier.add(
                    listeDeRecherche.get(i).getCategorie().getLibelle() + ";" +
                            listeDeRecherche.get(i).getMarque().getNom() + ";" +
                            listeDeRecherche.get(i).getScoreNutritionnel() + ";" +
                            listeDeRecherche.get(i).AfficherListeIngredient(listeDeRecherche, i) + ";" +
                            listeDeRecherche.get(i).getEnergie100g() + ";" +
                            listeDeRecherche.get(i).getGraisse100g() + ";" +
                            listeDeRecherche.get(i).getSucres100g() + ";" +
                            listeDeRecherche.get(i).getFibres100g() + ";" +
                            listeDeRecherche.get(i).getProteines100g() + ";" +
                            listeDeRecherche.get(i).getSel100g() + ";" +
                            listeDeRecherche.get(i).getVitA100g() + ";" +
                            listeDeRecherche.get(i).getVitD100g() + ";" +
                            listeDeRecherche.get(i).getVitE100g() + ";" +
                            listeDeRecherche.get(i).getVitK100g() + ";" +
                            listeDeRecherche.get(i).getVitC100g() + ";" +
                            listeDeRecherche.get(i).getVitB1100g() + ";" +
                            listeDeRecherche.get(i).getVitB2100g() + ";" +
                            listeDeRecherche.get(i).getVitPP100g() + ";" +
                            listeDeRecherche.get(i).getVitB6100g() + ";" +
                            listeDeRecherche.get(i).getVitB9100g() + ";" +
                            listeDeRecherche.get(i).getVitB12100g() + ";" +
                            listeDeRecherche.get(i).getCalcium100g() + ";" +
                            listeDeRecherche.get(i).getMagnesium100g() + ";" +
                            listeDeRecherche.get(i).getIron100g() + ";" +
                            listeDeRecherche.get(i).getFer100g() + ";" +
                            listeDeRecherche.get(i).getBetaCarotene100g() + ";" +
                            listeDeRecherche.get(i).AfficherListeAllergene(listeDeRecherche,i) + ";" +
                            listeDeRecherche.get(i).AfficherListeAdditif(listeDeRecherche,i)
            );
        }
        Files.write(path,listeTrier);
    }

    public void rechercherMeilleurProduitPourCategorieEtMarque(String categorie,String marque,ArrayList<Produit> listeproduit) throws IOException
    {
        ArrayList<Produit> listeDeRecherche = new ArrayList<>();
        ArrayList<String> listeTrier = new ArrayList<>();
        Path path = Paths.get("D:/rechercheCategorieEtMarque.csv");
        for (int i = 0; i < listeproduit.size(); i++)
        {
            //System.out.println(listeproduit.get(i).getMarque().getNom());
            if(listeproduit.get(i).getCategorie().getLibelle().startsWith(categorie) && listeproduit.get(i).getMarque().getNom().startsWith(marque))
            {
                listeDeRecherche.add(listeproduit.get(i));
            }
        }
        Collections.sort(listeDeRecherche);
        listeTrier.add("categorie;marque;nutritionGradeFr;ingredients;energie100g;graisse100g;sucres100g;fibres100g;proteines100g;sel100g;vitA100g;vitD100g;vitE100g;vitK100g;vitC100g;vitB1100g;vitB2100g;vitPP100g;vitB6100g;vitB9100g;vitB12100g;calcium100g;magnesium100g;iron100g;fer100g;betaCarotene100g;allergenes;additifs;");

        for (int i = 0; i < listeDeRecherche.size(); i++)
        {
            listeTrier.add(
                    listeDeRecherche.get(i).getCategorie().getLibelle() + ";" +
                            listeDeRecherche.get(i).getMarque().getNom() + ";" +
                            listeDeRecherche.get(i).getScoreNutritionnel() + ";" +
                            listeDeRecherche.get(i).AfficherListeIngredient(listeDeRecherche, i) + ";" +
                            listeDeRecherche.get(i).getEnergie100g() + ";" +
                            listeDeRecherche.get(i).getGraisse100g() + ";" +
                            listeDeRecherche.get(i).getSucres100g() + ";" +
                            listeDeRecherche.get(i).getFibres100g() + ";" +
                            listeDeRecherche.get(i).getProteines100g() + ";" +
                            listeDeRecherche.get(i).getSel100g() + ";" +
                            listeDeRecherche.get(i).getVitA100g() + ";" +
                            listeDeRecherche.get(i).getVitD100g() + ";" +
                            listeDeRecherche.get(i).getVitE100g() + ";" +
                            listeDeRecherche.get(i).getVitK100g() + ";" +
                            listeDeRecherche.get(i).getVitC100g() + ";" +
                            listeDeRecherche.get(i).getVitB1100g() + ";" +
                            listeDeRecherche.get(i).getVitB2100g() + ";" +
                            listeDeRecherche.get(i).getVitPP100g() + ";" +
                            listeDeRecherche.get(i).getVitB6100g() + ";" +
                            listeDeRecherche.get(i).getVitB9100g() + ";" +
                            listeDeRecherche.get(i).getVitB12100g() + ";" +
                            listeDeRecherche.get(i).getCalcium100g() + ";" +
                            listeDeRecherche.get(i).getMagnesium100g() + ";" +
                            listeDeRecherche.get(i).getIron100g() + ";" +
                            listeDeRecherche.get(i).getFer100g() + ";" +
                            listeDeRecherche.get(i).getBetaCarotene100g() + ";" +
                            listeDeRecherche.get(i).AfficherListeAllergene(listeDeRecherche,i) + ";" +
                            listeDeRecherche.get(i).AfficherListeAdditif(listeDeRecherche,i)
            );
        }
        Files.write(path,listeTrier);
    }








}
