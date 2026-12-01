public class Main {
    public static void main(String[] args) {

        Biblioteca biblioteca = new Biblioteca();
        MenuTerminal menu = new MenuTerminal(biblioteca);

        menu.iniciar();

    }

}
