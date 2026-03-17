package com.taller.patrones.infrastructure.combat.damageStrategy;

import com.taller.patrones.domain.SimpleAttack;
import com.taller.patrones.domain.Character;

public interface DamageFormula {
    int calculateDamage(Character attacker, Character defender, SimpleAttack attack);
}
