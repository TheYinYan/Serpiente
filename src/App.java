public class App {
    public static final String CLEAN_SCREEN = "\033[H\033[2J";

    public static void main(String[] args) throws Exception {
        int ancho = 5;
        int longitud = Integer.parseInt(System.console().readLine("Altura de la serpiente; "));
        do {

            for (int i = 0; i < longitud; i++) {
                for (int j = 1; j <= ancho; j++) {
                    int desplazamiento = (int) (Math.random() * 3 + 1);

                    if (i == 0 && j == (ancho / 2)) {
                        System.out.print("@");
                    } else if (i > 0) {
                        System.out.println((desplazamiento == 1) ? "*  "
                                : (desplazamiento == 2) ? " * " : "  *");
                    }

                }
                Thread.sleep(200);
                System.out.println(CLEAN_SCREEN);

            }
        } while (true);
    }
}
