public class Decisiones {

    static void main() {
        int fechaDeLanzamiento = 1999;
        boolean incluidoEnElPlan = true;
        double notaDeLaPelicula = 8.2;
        String tipoPlan = "plus";

        if(fechaDeLanzamiento >= 2022)
        {
            IO.println("Peliculas más populares");
        }else{
            IO.println("Peliculas retro que aún vale la pena ver");
        }

        if(incluidoEnElPlan && tipoPlan.equals("plus"))
        {
            IO.println("Disfrute de su pelicula");
        } else {
            IO.println("Película no disponible para su plan actual");
        }
    }
}
