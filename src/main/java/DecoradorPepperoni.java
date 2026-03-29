public class DecoradorPepperoni extends Decorador{
    public DecoradorPepperoni(Pizza pizza){
        super(pizza);
    }

    @Override
    public String getDescricion() {
        return pizza.getDescricion()+" + Pepperoni ";
    }

    @Override
    public double getPrecio() {
        return pizza.getPrecio()+5000;
    }

    @Override
    public double getImpuesto() {
        return pizza.getImpuesto()+0.01;
    }

    @Override
    public double getPrecioTotal() {
        return getPrecio() * (1 + getImpuesto());
    }
}
