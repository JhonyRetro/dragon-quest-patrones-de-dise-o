package com.taller.patrones.infrastructure.combat.damageStrategy;

import com.taller.patrones.domain.SimpleAttack;
import com.taller.patrones.domain.Character;

public class NormalDamage implements DamageFormula {
    @Override
    public int calculateDamage(Character attacker, Character defender, SimpleAttack attack) {
        int raw = attacker.getAttack() * attack.getBasePower() / 100;
        return Math.max(1, raw - defender.getDefense());
    }
}
