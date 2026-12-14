package patronBuilder;

public final class Dish {

    final String name;
    private final boolean vegan;
    private final boolean glutenFree;
    private final String supplement;


    private Dish(Builder b) {
        this.name = b.name;
        this.vegan = b.vegan;
        this.glutenFree = b.glutenFree;
        this.supplement = b.supplement;
    }

    public String name() {
        return name;
    }

    public boolean isVegan() {
        return vegan;
    }

    public boolean isGlutenFree() {
        return glutenFree;
    }

    public String supplement() {
        return supplement;
    }

    static Builder builder(String name) {
        return new Builder(name);
    }

    static final class Builder {
        private final String name;
        private boolean vegan;
        private boolean glutenFree;
        private String supplement;

        private Builder(String name) {
            this.name = name;
        }

        Builder vegan() {
            this.vegan = true;
            return this;
        }

        Builder glutenFree() {
            this.glutenFree = true;
            return this;
        }

        Builder supplement(String s) {
            this.supplement = s;
            return this;
        }

        Dish build() {
            return new Dish(this);
        }

    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(name);
        if (vegan)      sb.append(" (Vegan)");
        if (glutenFree) sb.append(" (Gluten Free)");
        if (supplement != null) sb.append(", Supplement: ").append(supplement);
        return sb.toString();
    }
}
