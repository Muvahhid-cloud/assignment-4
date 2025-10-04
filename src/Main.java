public class Main {
    public static void main(String[] args) {
        Shape redSquare = new Square(new Red());
        Shape greenCircle = new Circle(new Green());
        Shape greenSquare = new Square(new Green());
        Shape redCircle = new Circle(new Red());

        redSquare.draw();
        greenCircle.draw();
        greenSquare.draw();
        redCircle.draw();
    }
}
