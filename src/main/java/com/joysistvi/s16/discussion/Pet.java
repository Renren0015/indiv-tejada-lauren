package com.joysistvi.s16.discussion;

public interface Pet {

    // Variable in an interface are automatically public static final (static constants)
    int MAX_PLAY_MINUTES = 30;

    // NOTE: Methods in an interface are automatically public abstract
    void play();


    void showAffection();

}

// OOP
