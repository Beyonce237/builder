package exemple.model;

public class MonteurPizzaMexicaine extends MonteurPizza {
    @Override
    public void monterPate() {
        pizza.setPate("fine");
    }

    @Override
    public void monterSauce() {
        pizza.setSauce("tomate épicée");
    }

    @Override
    public void monterGarniture() {
        pizza.setGarniture("bœuf haché+poivrons+maïs");
    }
}
