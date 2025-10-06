package Builder.student;

public class Client {
    public static void  main(String[] Args){
//        Student.Builder builder= Student.getBuilder();
//        builder.setName("vishnu");
//        builder.setAge(24);
//        builder.setPsp(94.78);
//        builder.setGradYear(2023);
//        Student student = builder.build();

//        Student student= Student.getBuilder()
//                .setName("vishnu")
//                .setAge(24)
//                .setPsp(95.4)
//                .setGradYear(2024)
//                .setBatch("June")
//                .build();

       Car car = Car.carBuilder()
               .setName("Innova")
               .setModel("v3")
               .setPrice(2300000)
               .setMfy(2020)
               .build();
        System.out.println("Debug");
    }


}
