package main;

import control.AppController;
import view.LoginView;

public class Main {
    public static void main(String[] args) {
        AppController controller = new AppController();

        controller.agregarUsuario(new model.Usuario("Juan Esteban Galán Echeverri", "202315194", "Estudiante", "Ingenería de Sistemas", "12345"));


        new LoginView(controller).setVisible(true);
    }
}
