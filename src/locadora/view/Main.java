import locadora.controller.Locadora;
import locadora.view.MenuGUI;

void main() {
    Locadora locadora = new Locadora();
    MenuGUI menu = new MenuGUI(locadora);
    menu.setVisible(true);
}
