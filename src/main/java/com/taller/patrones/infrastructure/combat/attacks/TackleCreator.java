package com.taller.patrones.infrastructure.combat.attacks;

import com.taller.patrones.domain.AttackType;
import com.taller.patrones.domain.SimpleAttack;

public class TackleCreator implements CombatAttackCreator {
    @Override
    public SimpleAttack getAttack() {
        return new SimpleAttack("Tackle", 40, AttackType.NORMAL);
    }
}