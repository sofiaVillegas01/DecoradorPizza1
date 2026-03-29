public class DecoradorJamon extends Decorador{
    public DecoradorJamon(Pizza pizza){
        super(pizza);
    }

    @Override
    public String getDescricion() {
        return pizza.getDescricion()+" + Jamon ";
    }

    @Override
    public double getPrecio() {
        return pizza.getPrecio()+4000;
    }

    @Override
    public double getImpuesto() {
        return pizza.getImpuesto()+0.05;
    }

    @Override
    public double getPrecioTotal() {
        return getPrecio() * (1 + getImpuesto());
    }
}
