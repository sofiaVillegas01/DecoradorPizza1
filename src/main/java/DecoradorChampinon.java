public class DecoradorChampinon extends Decorador{


    public DecoradorChampinon(Pizza pizza){
        super(pizza);
    }

    @Override
    public String getDescricion() {
        return pizza.getDescricion()+" + Champiñon ";
    }

    @Override
    public double getPrecio() {
        return pizza.getPrecio()+2500;
    }

    @Override
    public double getImpuesto() {
        return pizza.getImpuesto()+0.04;
    }
    @Override
    public double getPrecioTotal() {
        return getPrecio() * (1 + getImpuesto());
    }

}
