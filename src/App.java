import models.Caja;
import models.Par;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("=== PRÁCTICA DE CLASES GENÉRICAS ===");
        System.out.println();
        System.out.println("--- Uso de Caja<T> ---");
        Caja<String> cajaTexto = new Caja<>("Hola mundo");
        Caja<Integer> cajaEntero = new Caja<>(100);
        Caja<Double> cajaDecimal = new Caja<Double>(9.75);
        System.out.println((cajaTexto));
        System.out.println(cajaEntero);
        System.out.println(cajaDecimal);
        boolean estaVacia = (cajaTexto.obtener() == null);
        System.out.println("¿La caja está vacía?: " + estaVacia);
        System.out.println("--- Uso de Par<K, V> ---");
        Par<Integer, String> par1 = new Par<>(1, "Juan Pérez");
        Par<String, Integer> par2 = new Par<>("Edad", 20);
        Par<String, Double> par3 = new Par<>("Promedio", 8.75);
        System.out.println(par1); 
        System.out.println(par2); 
        System.out.println(par3);

    }
}
