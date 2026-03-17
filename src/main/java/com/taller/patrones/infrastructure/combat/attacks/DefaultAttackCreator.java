package com.taller.patrones.infrastructure.combat.attacks;

import com.taller.patrones.domain.AttackType;
import com.taller.patrones.domain.SimpleAttack;

public class DefaultAttackCreator implements CombatAttackCreator {
    @Override
    public SimpleAttack getAttack() {
        return new SimpleAttack("Hit", 30, AttackType.NORMAL);
    }
}
