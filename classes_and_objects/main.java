package classes_and_objects;

public class main {
  public static void main(String[] args) {
    Robot r1 = new Robot("Robo", 50, "red");
    r1.introduceSelf();
  
    Person p1 = new Person("Alice", 30, r1);
    p1.greet();
    p1.showRobot();
  }
}