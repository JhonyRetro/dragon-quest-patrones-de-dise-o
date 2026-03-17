package com.taller.patrones.infrastructure.combat.damageStrategy;

import com.taller.patrones.domain.SimpleAttack;
import com.taller.patrones.domain.Character;

public class SpecialDamage implements DamageFormula {
    @Override
    public int calculateDamage(Character attacker, Character defender, SimpleAttack attack) {
        int raw = attacker.getAttack() * attack.getBasePower() / 100;
        int effectiveDef = defender.getDefense() / 2;
        return Math.max(1, raw - effectiveDef);
    }
}
