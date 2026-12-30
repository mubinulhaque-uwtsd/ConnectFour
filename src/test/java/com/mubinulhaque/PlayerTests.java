package com.mubinulhaque;

import net.datafaker.Faker;
import org.junit.jupiter.api.Test;

import java.util.Locale;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PlayerTests {
    static Faker faker = new Faker(Locale.UK);

    @Test
    void createPlayer() {
        String name = faker.name().fullName();
        Player newPlayer = new Player(name);

        assertEquals(newPlayer.getName(), name);
    }
}