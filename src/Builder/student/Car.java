package Builder.student;

public class Car {
    private String name;
    private String model;
    private double price;
    private int mfy;
    private Car(Builder builder){
        this.name= builder.name;
        this.model= builder.model;
        this.price= builder.price;
        this.mfy= builder.mfy;

    }
    public static Builder carBuilder(){
        return new Builder();
    }
    static class Builder{
        private String name;
        private String model;
        private double price;
        private int mfy;


        public String getName() {
            return name;
        }

        public Builder setName(String name) {
            this.name = name;
            return this;
        }

        public String getModel() {
            return model;
        }

        public Builder setModel(String model) {
            this.model = model;
            return this;
        }

        public double getPrice() {
            return price;
        }

        public Builder setPrice(double price) {
            this.price = price;
            return this;
        }

        public int getMfy() {
            return mfy;
        }

        public Builder setMfy(int mfy) {
            this.mfy = mfy;
            return this;
        }

        public Car build(){
            if(this.getMfy()<2022){
                throw new RuntimeException("Old car can't be bought here...");
            }
            if(this.getPrice()>3000000){
                throw new RuntimeException("price is too high. come up with a better deal");
            }
            return new Car(this);
        }

    }
}
