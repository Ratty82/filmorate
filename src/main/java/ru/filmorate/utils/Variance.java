package ru.filmorate.utils;

public interface Variance {

    public default <T> T getVariant(T x, T y) {
        if (x == null) {
            return y;
        } else {
            return x;
        }
    }
}