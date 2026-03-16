package com.taller.patrones.infrastructure.combat.attacks;

import com.taller.patrones.domain.Attack;

public class PoisonStingCreator implements CombatAttackCreator {
    @Override
    public Attack getAttack() {
        return new Attack("Poison Sting", 20, Attack.AttackType.STATUS);
    }
}
