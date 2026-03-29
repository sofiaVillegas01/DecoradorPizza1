public class Main {
    public static void main(String[] args) {
        Pizza pizza1 = new PizzaBasica();
        pizza1 = new DecoradorChampinon(pizza1);
        pizza1 = new DecoradorJamon(pizza1);
        pizza1 = new DecoradorQueso(pizza1);
        pizza1 = new DecoradorPepperoni(pizza1);
        pizza1 = new DecoradorTomate(pizza1);

        Pizza pizza2 = new PizzaBasica();
        pizza2 = new DecoradorChampinon(pizza2);
        pizza2 = new DecoradorQueso(pizza2);
        pizza2 = new DecoradorPepperoni(pizza2);

        // Imprimir en consola
        System.out.println("Pizza 1 ");
        System.out.println("Descripción : " + pizza1.getDescricion());
        System.out.println("Precio      : $" + pizza1.getPrecio());
        System.out.println("  Impuesto: "+(pizza1.getPrecio()*100)+"%");
        System.out.println("    Precio Total:$  "+pizza1.getPrecioTotal());

        System.out.println("Pizza 2");
        System.out.println("Descripción : " + pizza2.getDescricion());
        System.out.println("Costo       : $" + pizza2.getPrecio());
        System.out.println("Impuesto     : " + (pizza2.getImpuesto() * 100) + "%");
        System.out.println("Precio total : $" + pizza2.getPrecioTotal());
    }
}

