public class DecoradorTomate extends Decorador{
    public DecoradorTomate(Pizza pizza){
        super(pizza);
    }

    @Override
    public String getDescricion() {
        return pizza.getDescricion()+" + Champiñon ";
    }

    @Override
    public double getPrecio() {
        return pizza.getPrecio()+2800;
    }

    @Override
    public double getImpuesto() {
        return pizza.getImpuesto()+0.5;
    }

    @Override
    public double getPrecioTotal() {
        return getPrecio() * (1 + getImpuesto());
    }
}
