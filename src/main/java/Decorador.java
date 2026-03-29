public abstract class Decorador implements Pizza{

    protected Pizza pizza;
    public Decorador(Pizza pizza){
        this.pizza=pizza;
    }

    @Override
    public String getDescricion() {
        return pizza.getDescricion();
    }
    @Override
    public double getPrecio(){
        return pizza.getPrecio();
    }

    @Override
    public double getImpuesto() {
        return 0;
    }

    @Override
    public double getPrecioTotal() {
        return 0;
    }
}
