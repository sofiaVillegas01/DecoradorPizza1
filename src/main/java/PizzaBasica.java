public class PizzaBasica implements Pizza{


    @Override
    public String getDescricion() {
        return "  Pizza muy basica osea sin nada de sabor   ";
    }
    @Override
    public double getPrecio() {
        return 15000;
    }

    @Override
    public double getImpuesto() {
        return 0.20;
    }

    @Override
    public double getPrecioTotal() {
        return getPrecio()+(getPrecio()*getImpuesto());
    }
}
