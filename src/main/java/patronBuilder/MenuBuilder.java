package patronBuilder;

public final class MenuBuilder {

    public interface Start {
        StarterStep withStarter(String name);
        MainCourseStep withMainCourse(String name);
    }

    public interface StarterStep {
        StarterStep isVegan();
        StarterStep isGlutenFree();
        MainCourseStep withMainCourse(String name);
    }

    public interface MainCourseStep {
        MainCourseStep isVegan();
        MainCourseStep isGlutenFree();
        MainCourseStep withSupplement(String supplement);

        DessertStep withDessert(String name);
        CoffeeStep withCoffee(String name);
        DrinkStep withDrink(String name);
        Menu build();
    }

    public interface DessertStep {
        DessertStep isVegan();
        DessertStep isGlutenFree();
        DrinkStep withDrink(String drink);
        Menu build();
    }

    public interface CoffeeStep {
        DrinkStep withDrink(String drink);
        Menu build();
    }

    public interface DrinkStep {
        Menu build();
    }

    private static final class Impl implements Start, StarterStep, MainCourseStep, DessertStep, CoffeeStep, DrinkStep {

        private Dish starter;
        private Dish mainCourse;
        private Dish dessert;
        private Dish coffee;
        private Dish drink;


        @Override
        public StarterStep withStarter(String name) {
            this.starter = Dish.builder(name).build();
            return this;
        }

        @Override
        public MainCourseStep withMainCourse(String name) {
            this.mainCourse = Dish.builder(name).build();
            return this;
        }

        @Override
        public Impl isVegan() {
            this.starter = flagVegan(this.starter);
            this.mainCourse = flagVegan(this.mainCourse);
            this.dessert = flagVegan(this.dessert);
            return this;
        }

        @Override
        public Impl isGlutenFree() {
            this.starter = flagGluten(this.starter);
            this.mainCourse = flagGluten(this.mainCourse);
            this.dessert = flagGluten(this.dessert);
            return this;
        }

        @Override
        public MainCourseStep withSupplement(String supplement) {
            this.mainCourse = rebuild(this.mainCourse, null, null, supplement);
            return this;
        }

        @Override
        public DessertStep withDessert(String name) {
            this.dessert = Dish.builder(name).build();
            return this;
        }

        @Override
        public CoffeeStep withCoffee(String name) {
            this.coffee = Dish.builder(name).build();
            return this;
        }

        @Override
        public DrinkStep withDrink(String name) {
            this.drink = Dish.builder(name).build();
            return this;
        }

        @Override
        public Menu build() {
            if (mainCourse == null) {
                throw new IllegalArgumentException("Main Course is required");
            }
            return new Menu(starter, mainCourse, dessert, coffee, drink);
        }

        private static Dish flagVegan(Dish dish) {
            if (dish == null)
                return null;
            Dish.Builder builder = Dish.builder(dish.name());
            if (dish.isVegan()) builder.vegan();
            if (dish.isGlutenFree()) builder.glutenFree();
            if (dish.supplement() != null) builder.supplement(dish.supplement());
            builder.vegan();
            return builder.build();
        }

        private static Dish flagGluten(Dish dish) {
            if (dish == null) return null;
            Dish.Builder builder = Dish.builder(dish.name());
            if (dish.isVegan())      builder.vegan();
            if (dish.isGlutenFree()) builder.glutenFree();
            if (dish.supplement() != null) builder.supplement(dish.supplement());
            builder.glutenFree();
            return builder.build();
        }

        private static Dish rebuild(Dish dish, Boolean vegan, Boolean gluten, String supplement) {
            if (dish == null) return null;
            Dish.Builder builder = Dish.builder(dish.name());
            if (Boolean.TRUE.equals(vegan) || dish.isVegan()) builder.vegan();
            if (Boolean.TRUE.equals(gluten) || dish.isGlutenFree()) builder.glutenFree();
            String sup = supplement != null ? supplement : dish.supplement();
            if (sup != null) builder.supplement(sup);
            return builder.build();
        }
    }
    public static Start builder() {
        return new Impl();
    }
}











