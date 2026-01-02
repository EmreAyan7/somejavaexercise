
class Student {
    String name;
    int age;

    void printInfo() {
        System.out.println(name +" - "+age);
    }
}

public class 1oop {
    public static void main (String[] args){
      Student s1 = new Student();
      s1.name = "EMRE";
      s1.age = 21;

      Student s2 = new Student();
      s2.name ="yigit";
      s2.age = 21;

      s1.printInfo();
      s2.printInfo();
    
    
    }
    
}



