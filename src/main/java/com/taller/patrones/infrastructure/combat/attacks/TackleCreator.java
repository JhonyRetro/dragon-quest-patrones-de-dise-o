package com.taller.patrones.infrastructure.combat.attacks;

import com.taller.patrones.domain.Attack;

public class TackleCreator implements CombatAttackCreator {
    @Override
    public Attack getAttack() {
        return new Attack("Tackle", 40, Attack.AttackType.NORMAL);
    }
}