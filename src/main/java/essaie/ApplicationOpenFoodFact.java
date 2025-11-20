package essaie;

import stock.Stock;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Stack;

public class ApplicationOpenFoodFact
{
    public static void main(String[] args) throws IOException {
        Application_Backend applicationBackend = new Application_Backend();
        applicationBackend.lancerApplication();
    }
}
