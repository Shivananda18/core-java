package com.xworkz.collections.optional;

public class Optional<T> {

    public java.util.Optional<String> getUserNameById(int userId) {



        if (userId==101) {
            return java.util.Optional.of("Shiva");
        } else {
            return java.util.Optional.empty();
        }
    }
}