package com.taller.patrones.infrastructure.combat.damageStrategy;

import com.taller.patrones.domain.Character;
import com.taller.patrones.domain.SimpleAttack;

import java.util.Random;

public class CriticalDamage implements DamageFormula {
    @Override
    public int calculateDamage(Character attacker, Character defender, SimpleAttack attack) {
        float p = 0.2f; // Y si lo vuelves una constante, mejor, pero buena idea
        Random randomNumber = new Random();
        if (randomNumber.nextFloat() < p) {
            int raw = attacker.getAttack() * attack.getBasePower() / 100;
            int critDamage = (int) (raw * 1.5f);
            return Math.max(1, critDamage);
        } else {
            return new NormalDamage().calculateDamage(attacker, defender,
                    attack); // Yo entendí en el enunciaod que si no se acertaba,
            // no se hacía daño
        }
    }
}
