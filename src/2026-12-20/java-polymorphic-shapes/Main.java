public class Main {
  public static void main(String[] args) {
    int w = Integer.parseInt(args[1]), h = Integer.parseInt(args[2]);
    Shape shape = args[0].equals("Square") ? new Square(w) : new Rectangle(w, h);
    System.out.println("Area: " + shape.area());
  }
}
abstract class Shape { abstract int area(); }
class Square extends Shape {
  int side; Square(int side) { this.side = side; }
  int area() { return side * side; }
}
class Rectangle extends Shape {
  int w, h; Rectangle(int w, int h) { this.w = w; this.h = h; }
  int area() { return w * h; }
}

