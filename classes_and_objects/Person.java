package classes_and_objects;

public class Person {
  String name;
  int age;
  Robot robot;

  Person(String n, int a, Robot rob) {
    name = n;
    age = a;
    robot = rob;
  }

  void greet() {
    System.out.println("Hello, I'm " + name);
  }

  void showRobot() {
    System.out.println("My robot is " + robot.name);
  }

}
