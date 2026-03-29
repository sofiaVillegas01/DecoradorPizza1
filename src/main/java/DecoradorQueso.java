public class DecoradorQueso extends Decorador{
    public DecoradorQueso(Pizza pizza){
        super(pizza);
    }

    @Override
    public String getDescricion() {
        return pizza.getDescricion()+" + Queso ";
    }

    @Override
    public double getPrecio() {
        return pizza.getPrecio()+3000;
    }

    @Override
    public double getImpuesto() {
        return pizza.getImpuesto()+0.003;
    }

    @Override
    public double getPrecioTotal() {
        return getPrecio() * (1 + getImpuesto());
    }

}
