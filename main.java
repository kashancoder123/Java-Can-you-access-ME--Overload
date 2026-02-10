class Student
{
    int id;
    String name;
    float stipend;

    Student(){}

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    Student(int id, String name, float stipend) {
        this.id = id;
        this.name = name;
        this.stipend = stipend;
    }

    void display() {
        System.out.println(this.id + " | " + this.name + " | " + this.stipend);
    }
 
} // Student

class Main
{
    public static void main(String[] args) {
        Student s1 = new Student(101, "Alice", 1500.0f);
        Student s2 = new Student(102, "Bob");
        Student s3 = new Student();

        s1.display();
        s2.display();
        s3.display();
    }
} // Main