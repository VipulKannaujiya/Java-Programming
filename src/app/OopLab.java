package app;

class Student{
    String name;
    int marks;
    Student(String name, int marks){
        this.name = name;
        this.marks = marks;
    }

    void display(){
        System.out.println("Name : " + name + " | Marks : " + marks);
    }
}

public class OopLab{
    public static void main(String[] args) {
        Student student1 = new Student("Johnny", 99);
        Student student2 = new Student("Micheal", 89);
        student1.display();
        student2.display();
    }
}