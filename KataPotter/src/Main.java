import java.util.ArrayList;
import java.util.Iterator;

public class Main {
    public static void main(String[] args) {
        Libro libro1 = new Libro("libro1");
        Libro libro2 = new Libro("libro2");
        Libro libro3 = new Libro("libro3");
        Libro libro4 = new Libro("libro4");
        Libro libro5 = new Libro("libro5");

        ArrayList<Libro> cesta = new ArrayList<Libro>();

        cesta.add(libro1);
        cesta.add(libro1);
        cesta.add(libro2);
        cesta.add(libro2);
        cesta.add(libro3);
        cesta.add(libro3);
        cesta.add(libro4);
        cesta.add(libro5);

        System.out.println("El precio total es de: " + comprarLibro(compararLibro(cesta)));
    }

    public static double comprarLibro(ArrayList<Integer> copias){
        double precioTotal = 0;

        for (int copia : copias){
            switch (copia){
                case 2:
                    precioTotal += ((copia*8) - (copia*8*0.05));
                    System.out.println(precioTotal);
                    break;
                case 3:
                    precioTotal += ((copia*8) - (copia*8*0.1));
                    System.out.println(precioTotal);
                    break;
                case 4:
                    precioTotal += ((copia*8) - (copia*8*0.2));
                    System.out.println(precioTotal);
                    break;
                case 5:
                    precioTotal +=  ((copia*8) - (copia*8*0.25));
                    System.out.println(precioTotal);
                    break;
                default:
                    precioTotal += 8;
                    System.out.println(precioTotal);
                    break;
            }
            precioTotal = Math.round(precioTotal * 100.00) / 100.00;
        }

        return precioTotal;
    }

    public static ArrayList<Integer> compararLibro(ArrayList<Libro> libros){
        ArrayList<Integer> copias = new ArrayList<Integer>();
        ArrayList<Libro> librosRepetidos = new ArrayList<>(libros);

        for (Libro libroUnico : libros) {
            int copiasTotales = 0;

            if (!librosRepetidos.contains(libroUnico) ) {
                continue;
            }

            Iterator<Libro> iteracion = librosRepetidos.iterator();

            while (iteracion.hasNext()) {
                Libro libroAComparar = iteracion.next();

                if (libroAComparar.name.equals(libroUnico.name)) {
                    copiasTotales++;
                    iteracion.remove();
                }
            }

            copias.add(copiasTotales);
        }

        return copias;
    }
}