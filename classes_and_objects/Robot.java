package classes_and_objects;
public class Robot {
   String name;
   int weight;
   String color;

   Robot(String n, int w, String c) {
       name = n;
       weight = w;
       color = c;
   }

   void introduceSelf() {
       System.out.println("Hi, I'm " + name);
   }
}
   