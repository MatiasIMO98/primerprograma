//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    IO.println("Bienvenido(a) a Screen Match");
    IO.println("Pelicula: Matrix");

    int fechaDeLanzamiento = 1999;
    boolean incluidoEnElPlan = true;
    double notaDeLaPelicula = 8.2;

    double media = (8.2 + 6.0 + 9.0) / 3;
    IO.println(media);

    String sinopsis = """
            Matrix es una paradoja
            La mejor película del fin del milenio
            Fué lanzada en: 
            """ + fechaDeLanzamiento;
    IO.println(sinopsis);

    int clasificacion = (int) (media/2);
    IO.println(clasificacion);



}
