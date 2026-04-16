package com.taller.patrones.domain;

import java.util.ArrayList;

/**
 * Bieen
 */
public class ComboAttack implements Attack {

    private ArrayList<Attack> attacks;

    public ComboAttack() {
        this.attacks = new ArrayList<>();
    }

    public void addAttack(Attack attack) {
        this.attacks.add(attack);
    }

    public void removeAttack(Attack attack) {
        for (Attack comboAttack : this.attacks) {
            if (comboAttack.getName().equals(attack.getName())) {
                this.attacks.remove(comboAttack);
                return;
            }
        }
    }

    @Override
    public String getName() {
        return "Combo!";
    }

    @Override
    public int getBasePower() {
        int basePower = 0;
        for (Attack attack : this.attacks) {
            basePower += attack.getBasePower();
        }
        return basePower;
    }

    @Override
    public AttackType getType() {
        return AttackType.COMBO;
    }
}
