package br.mack.labirinto.core;

import java.util.Random;

public class RNG {
    private final Random rnd;

    public RNG(int seed) {
        this.rnd = new Random(seed);
    }

    // inclusive
    public int nextIntInclusive(int min, int max) {
        if (min > max) throw new IllegalArgumentException("min>max");
        return rnd.nextInt(max - min + 1) + min;
    }
}
