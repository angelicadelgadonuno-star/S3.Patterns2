package patronBuilder;

import java.util.Optional;

public class Menu {
    private final Dish starter;
    private final Dish mainCourse;
    private final Dish dessert;
    private final Dish coffee;
    private final Dish drink;

    public Menu(Dish starter, Dish mainCourse, Dish dessert, Dish coffee, Dish drink) {
        this.starter = starter;
        this.mainCourse = mainCourse;
        this.dessert = dessert;
        this.coffee = coffee;
        this.drink = drink;
    }

    public Optional<Dish> starter() {
        return Optional.ofNullable(starter);
    }

    public Dish mainCourse() {
        return mainCourse;
    }

    public Optional<Dish> dessert() {
        return Optional.ofNullable(dessert);
    }

    public Optional<Dish> coffee() {
        return Optional.ofNullable(coffee);
    }

    public Optional<Dish> drink() {
        return Optional.ofNullable(drink);
    }

    public boolean isHalfMenu() {
        return starter == null && dessert == null && coffee == null;
    }

    public boolean isKidsMenu() {
        return starter == null && drink != null && dessert != null && coffee == null;
    }
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Menu:\n");
        starter().ifPresent(d -> sb.append(" - Starters: ").append(d).append('\n'));
        sb.append(" - Main Course: ").append(mainCourse).append('\n');
        dessert().ifPresent(d -> sb.append(" - Desserts: ").append(d).append('\n'));
        coffee().ifPresent(d -> sb.append(" - Coffee: ").append(d).append('\n'));
        drink().ifPresent(d -> sb.append(" - Drinks: ").append(d).append('\n'));
        return sb.toString();
    }
}
