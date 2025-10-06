package Builder.pizza;

public class Pizza {
    private String size;
    private boolean cheese;
    private boolean pepperoni;
    private boolean bacon;

    private Pizza(Builder builder){
        this.size=builder.size;
        this.cheese=builder.cheese;
        this.pepperoni=builder.pepperoni;
        this.bacon=builder.bacon;
    }

    public static Builder getBuilder(){
        return new Builder();
    }
    public static class Builder{
        private String size;
        private boolean cheese;
        private boolean pepperoni;
        private boolean bacon;

        public Builder setSize(String size) {
            this.size = size;
            return this;
        }

        public Builder setCheese(boolean cheese) {
            this.cheese = cheese;
            return this;
        }

        public Builder setPepperoni(boolean pepperoni) {
            this.pepperoni = pepperoni;
            return this;
        }

        public Builder setBacon(boolean bacon) {
            this.bacon = bacon;
            return this;
        }

        public Pizza build(){
            return new Pizza(this);
        }
    }
}
