package prototype;

public class IntelligentStudent extends Student{
    private int iq;
    private double scholarship;

    IntelligentStudent(Student student){
        super(student);
        this.iq=iq;
        this.scholarship=scholarship;
    }

    public int getIq() {
        return iq;
    }

    public void setIq(int iq) {
        this.iq = iq;
    }

    public double getScholarship() {
        return scholarship;
    }

    public void setScholarship(double scholarship) {
        this.scholarship = scholarship;
    }

    public IntelligentStudent clone(){
        return new IntelligentStudent(this);
    }
}
