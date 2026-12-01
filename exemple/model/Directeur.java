package exemple.model;

public class Directeur {
    public Pizza construirePizzaPiquante() {
        MonteurPizza pizzap = new MonteurPizzaPiquante();
        return pizzap.getPizza();
    }

    public Pizza construirePizzaReine() {
        MonteurPizza pizzaReine = new MonteurPizzaReine();
        return pizzaReine.getPizza();
    }

    public Pizza construirePizzaMexicaine() {
        MonteurPizza pizzaMexicaine = new MonteurPizzaMexicaine();
        return pizzaMexicaine.getPizza();
    }
}
