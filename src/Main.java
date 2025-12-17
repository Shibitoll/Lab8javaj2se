public class Main {
    public static void main(String[] args) {
        CharacterView view = new CharacterView();
        new CharacterController(view); // Зв'язуємо MVC
        view.setVisible(true);
    }
}