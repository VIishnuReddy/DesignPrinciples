package Builder.student;

public class Student {
    private String name;
    private int age;
    private double psp;
    private String batch;
    private int gradYear;

    private Student( Builder builder){
        this.name=builder.getName();
        this.age= builder.getAge();
        this.psp= builder.psp;
        this.batch= builder.batch;
        this.gradYear= builder.getGradYear();
    }

    public static Builder getBuilder(){
         return  new Builder();
    }


    public static class Builder {

        private String name;
        private int age;
        private double psp;
        private String batch;
        private int gradYear;

        public String getName() {
            return name;
        }

        public Builder setName(String name) {
            this.name = name;
            return this;
        }

        public int getAge() {
            return age;
        }

        public Builder setAge(int age) {
            this.age = age;
            return this;
        }

        public double getPsp() {
            return psp;
        }

        public Builder setPsp(double psp) {
            this.psp = psp;
            return this;
        }

        public String getBatch() {
            return batch;
        }

        public Builder setBatch(String batch) {
            this.batch = batch;
            return this;
        }

        public int getGradYear() {
            return gradYear;
        }

        public Builder setGradYear(int gradYear) {
            this.gradYear = gradYear;
            return this;
        }

        public Student build(){
            if(this.getGradYear()<=2022){
                throw new RuntimeException("Graduation year must be after 2022");
            }
            return new Student(this);
        }
    }

}
