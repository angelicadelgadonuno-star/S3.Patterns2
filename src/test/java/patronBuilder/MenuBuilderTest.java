package patronBuilder;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MenuBuilderTest {

    @Test
    void executiveMenuHasAllCourses() {
        Menu exec = MenuBuilder.builder()
                .withStarter("Soup").isVegan().isGlutenFree()
                .withMainCourse("Steak").withSupplement("extra Salad")
                .withDessert("cheesecake")
                .withDrink("red wine")
                .build();

        assertTrue(exec.starter().isPresent());
        assertEquals("Steak", exec.mainCourse().name);
        assertEquals("extra Salad", exec.mainCourse().supplement());
        assertTrue(exec.dessert().isPresent());
        assertTrue(exec.drink().isPresent());
        assertTrue(exec.starter().get().isVegan());
        assertTrue(exec.starter().get().isGlutenFree());
        assertFalse(exec.isHalfMenu());
        assertFalse(exec.isKidsMenu());
    }

    @Test
    void kidsMenuDoesNotHaveStarter() {
        Menu kids = MenuBuilder.builder()
                .withMainCourse("Mac & Cheese")
                .withDessert("cake")
                .withDrink("orange juice")
                .build();
        assertFalse(kids.starter().isPresent());
        assertTrue(kids.dessert().isPresent());
        assertTrue(kids.drink().isPresent());
        assertFalse(kids.coffee().isPresent());
        assertTrue(kids.isKidsMenu());
        assertFalse(kids.isHalfMenu());
    }

    @Test
    void halfMenuIsOnlyMainAndDrink() {
        Menu half = MenuBuilder.builder()
                .withMainCourse("Fried Chicken")
                .withDrink("CocaCola")
                .build();

        assertFalse(half.starter().isPresent());
        assertFalse(half.dessert().isPresent());
        assertFalse(half.coffee().isPresent());
        assertFalse(half.mainCourse().isVegan());
        assertTrue(half.drink().isPresent());
        assertTrue(half.isHalfMenu());
    }

    @Test
    void menuWithoutDrink() {
        Menu noDrink = MenuBuilder.builder()
                .withMainCourse("Mushrooms risotto")
                .isVegan().isGlutenFree()
                .withDessert("Plumb cake")
                .build();

        assertFalse(noDrink.drink().isPresent());
        assertFalse(noDrink.starter().isPresent());
        assertTrue(noDrink.mainCourse().isVegan());
        assertTrue(noDrink.dessert().isPresent());

    }

    @Test
    void coffeeInsteadOfDessert() {
        Menu coffee = MenuBuilder.builder()
                .withStarter("Saldad").isVegan().isGlutenFree()
                .withMainCourse("Fillet of Fish")
                .withCoffee("Coffee")
                .withDrink("White wine")
                .build();
        assertTrue(coffee.starter().isPresent());
        assertFalse(coffee.dessert().isPresent());
        assertTrue(coffee.drink().isPresent());
    }

    @Test
    void noDrinkMenu() {
        Menu noDrink = MenuBuilder.builder()
                .withMainCourse("Meatballs")
                .withDessert("Jello")
                .build();

        assertFalse(noDrink.drink().isPresent());
        assertTrue(noDrink.dessert().isPresent());
    }

}

