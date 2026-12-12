package com.fourdots.ai;

public enum Difficulty {

    BEGINNER(1),
    INTERMEDIATE(3),
    ADVANCED(5),
    EXPERT(7);

    private final int searchDepth;

    Difficulty(int searchDepth) {
        this.searchDepth = searchDepth;
    }

    public int getSearchDepth() {
        return searchDepth;
    }

    public String getDisplayName() {
        String name = name().toLowerCase();
        return Character.toUpperCase(name.charAt(0))
                + name.substring(1);
    }
}