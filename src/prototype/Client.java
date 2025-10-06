package prototype;

public class Client {
    public static void main(String[] args) {
        StudentRegistry studentRegistry = new StudentRegistry();
        fillRegistry(studentRegistry);

        Student vishnu= studentRegistry.getStudent("Aug2023").clone();
        vishnu.setName("vishnu");
        vishnu.setPsp(73);

        Student das= studentRegistry.getStudent("Aug2023").clone();
        das.setName("das");
        das.setPsp(64);

        IntelligentStudent deva=(IntelligentStudent) studentRegistry.getStudent("AugIntelligent2023").clone();
        deva.setName("deva");
        deva.setIq(93);


       System.out.println("debug");

    }

    public static void fillRegistry(StudentRegistry studentRegistry){
        Student Aug2023Batch= new Student();
        Aug2023Batch.setBatch("Aug2023");
        studentRegistry.register("Aug2023",Aug2023Batch);

        Student Aug2023IntelligentBatch = new Student();
        Aug2023IntelligentBatch.setBatch("Aug2023");
        studentRegistry.register("AugIntelligent2023", Aug2023IntelligentBatch);
    }
}
