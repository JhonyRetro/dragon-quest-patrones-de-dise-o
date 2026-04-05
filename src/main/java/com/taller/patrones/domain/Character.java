package com.taller.patrones.domain;

/**
 * Revisa mi builder:
 * <p>
 * https://github.com/AnaGciaSchz/dragon-quest-patrones/blob/solucion-ana/src/main/java/com/taller/patrones/domain/model/Character.java
 */
public class Character {

    private final String name;
    private final int maxHp;
    private final int attack;
    private final int defense;
    private final int speed;
    private int currentHp;

    public Character(String name, int maxHp, int attack, int defense,
                     int speed) { //Con un builder, esto sobra. Necesitarías un constructor vacío para empezar
        this.name = name;
        this.maxHp = maxHp;
        this.currentHp = maxHp;
        this.attack = attack;
        this.defense = defense;
        this.speed = speed;
    }

    public Character(
            Builder builder) { //La idea no es tener un constructor que reciba un builder, es que el builder cree el objeto.
        this.name = builder.name;
        this.maxHp = builder.hp;
        this.currentHp = builder.hp;
        this.attack = builder.attack;
        this.defense = builder.defense;
        this.speed = builder.speed;
    }

    public String getName() {
        return name;
    }

    public int getCurrentHp() {
        return currentHp;
    }

    public int getMaxHp() {
        return maxHp;
    }

    public int getAttack() {
        return attack;
    }

    public int getDefense() {
        return defense;
    }

    public int getSpeed() {
        return speed;
    }

    public void takeDamage(int damage) {
        this.currentHp = Math.max(0, currentHp - damage);
    }

    public void heal(int damage) {
        this.currentHp = Math.min(maxHp, this.currentHp + damage);
    }

    public boolean isAlive() {
        return currentHp > 0;
    }

    public double getHpPercentage() {
        return maxHp > 0 ? (double) currentHp / maxHp * 100 : 0;
    }

    public static class Builder {
        private String name;
        private int hp;
        private int attack;
        private int defense;
        private int speed;

        public Character build() {
            return new Character(this);
        }

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder hp(int hp) {
            this.hp = hp;
            return this;
        }

        public Builder attack(int attack) {
            this.attack = attack;
            return this;
        }

        public Builder defense(int defense) {
            this.defense = defense;
            return this;
        }

        public Builder speed(int speed) {
            this.speed = speed;
            return this;
        }
    }
}
