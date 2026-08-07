package com.example.gather.enums;


public enum FoodCategory {
    BREAKFAST("Beverage", 1),
    LUNCH("Lunch", 2),
    DINNER("Dinner", 3),
    SNACK("Snack", 4),
    BEVERAGE("Beverage", 5),;

    private final String value;
    private final int id;

    FoodCategory(String value, int id) {
        this.value = value;
        this.id = id;
    }

    public String getValue() {
        return value;
    }
    public int getId() {
        return id;
    }

}
