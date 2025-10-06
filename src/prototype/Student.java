package prototype;

public class Student implements Prototype<Student>{
    private int id;
    private String name;
    private int age;
    private String Batch;
    private double psp;

    public Student(){

    }

    public Student(Student student){
        this.id=student.id;
        this.name=student.name;
        this.age=student.age;
        this.Batch=student.Batch;
        this.psp=student.psp;
    }
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getBatch() {
        return Batch;
    }

    public void setBatch(String batch) {
        Batch = batch;
    }

    public double getPsp() {
        return psp;
    }

    public void setPsp(double psp) {
        this.psp = psp;
    }

    @Override
    public Student clone() {
        Student student = new Student();
        return new Student(student);
    }
}
