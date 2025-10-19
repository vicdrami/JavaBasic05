import java.util.ArrayList;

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

    public static int comprarLibro(ArrayList<Integer> copias){
        int precioTotal = 0;

        for (int copia : copias){
            switch (copia){
                case 2:
                    precioTotal += precioTotal + ((copia*8) - (copia*8*0.05));
                    break;
                case 3:
                    precioTotal += precioTotal + ((copia*8) - (copia*8*0.1));
                    break;
                case 4:
                    precioTotal += precioTotal + ((copia*8) - (copia*8*0.2));
                    break;
                case 5:
                    precioTotal += precioTotal + ((copia*8) - (copia*8*0.25));
                    break;
                default:
                    precioTotal = precioTotal + 8;
                    break;
            }
        }

        return precioTotal;
    }

    public static ArrayList<Integer> compararLibro(ArrayList<Libro> libros){
        ArrayList<Integer> copias = new ArrayList<Integer>();

        for (Libro libro : libros){
            int copiasTotales = 0;

            for (Libro libroAComparar : libros){
                if (libroAComparar.name.equals(libro.name)) {
                    copiasTotales++;
                }
            }

            copias.add(copiasTotales);
        }

        return copias;
    }
}