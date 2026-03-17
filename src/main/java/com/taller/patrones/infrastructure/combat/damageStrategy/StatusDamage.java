package com.taller.patrones.infrastructure.combat.damageStrategy;

import com.taller.patrones.domain.SimpleAttack;
import com.taller.patrones.domain.Character;

public class StatusDamage implements DamageFormula {
    @Override
    public int calculateDamage(Character attacker, Character defender, SimpleAttack attack) {
        return 0;
    }
}
