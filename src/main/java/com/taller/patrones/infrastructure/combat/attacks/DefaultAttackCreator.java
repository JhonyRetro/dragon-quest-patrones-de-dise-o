package com.taller.patrones.infrastructure.combat.attacks;

import com.taller.patrones.domain.Attack;

public class DefaultAttackCreator implements CombatAttackCreator {
    @Override
    public Attack getAttack() {
        return new Attack("Hit", 30, Attack.AttackType.NORMAL);
    }
}
