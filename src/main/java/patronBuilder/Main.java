package patronBuilder;

public class Main {
    public static void main(String[] args) {

        Menu executive = MenuBuilder.builder()
                .withStarter("Mediterranean salad").isVegan().isGlutenFree()
                .withMainCourse("Steak").withSupplement("extra side dish")
                .withDessert("cheese cake")
                .withDrink("red wine")
                .build();

        Menu kids = MenuBuilder.builder()
                .withMainCourse("Mac & Cheese")
                .withDessert("Vanilla ice cream")
                .withDrink("orange juice")
                .build();

        Menu halfMenu = MenuBuilder.builder()
                .withMainCourse("Risotto").isVegan()
                .withCoffee("espresso")
                .withDrink("water")
                .build();

        Menu noDrink = MenuBuilder.builder()
                .withMainCourse("hamburger")
                .withDessert("Catalan cream")
                .build();

        System.out.println("=== Executive Menu ===");
        System.out.println(executive);
        System.out.println("isHalfMenu? " + executive.isHalfMenu());
        System.out.println("isKidsMenu? " + executive.isKidsMenu());

        System.out.println("=== Kids Menu ===");
        System.out.println(kids);
        System.out.println("isKidsMenu? " + kids.isKidsMenu());

        System.out.println("=== Half Menu ===");
        System.out.println(halfMenu);
        System.out.println("isHalfMenu? " + halfMenu.isHalfMenu());

        System.out.println("=== No drinks Menu ===");
        System.out.println(noDrink);

        try {
            MenuBuilder.builder().withMainCourse("X").withDrink("water").build();
        } catch (IllegalStateException e) {
            System.out.println("✔ Expected error: " + e.getMessage());
        }
    }
}

