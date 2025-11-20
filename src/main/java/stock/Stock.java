package stock;

import produit.Produit;

import java.util.ArrayList;

public class Stock
{
    private ArrayList<Produit> listeProduit;

    public Stock(ArrayList<Produit> listeProduit) {
        this.listeProduit = listeProduit;
    }

    public ArrayList<Produit> getListeProduit() {
        return listeProduit;
    }

    public void setListeProduit(ArrayList<Produit> listeProduit) {
        this.listeProduit = listeProduit;
    }
}
