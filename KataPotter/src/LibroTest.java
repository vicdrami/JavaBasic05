import org.junit.Test;

import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class LibroTest {
        @Test
        public void compararLibroTest(){
            Libro libro1 = new Libro("libro1");
            Libro libro2 = new Libro("libro2");
            Libro libro3 = new Libro("libro3");
            Libro libro4 = new Libro("libro4");
            Libro libro5 = new Libro("libro5");

            ArrayList<Libro> cesta = new ArrayList<>();

            cesta.add(libro1);
            cesta.add(libro1);
            cesta.add(libro1);
            cesta.add(libro1);
            cesta.add(libro1);

            cesta.add(libro2);
            cesta.add(libro2);
            cesta.add(libro2);
            cesta.add(libro2);


            cesta.add(libro3);
            cesta.add(libro3);
            cesta.add(libro3);

            cesta.add(libro4);
            cesta.add(libro4);

            cesta.add(libro5);

            assertEquals( new ArrayList<>(Arrays.asList(5, 4, 3, 2, 1)), Main.compararLibro(cesta));
        }

        public void comprarLibroTest(){
            assertEquals( 100.4, new ArrayList<>(Arrays.asList(5, 4, 3, 2, 1)));
        }

}
