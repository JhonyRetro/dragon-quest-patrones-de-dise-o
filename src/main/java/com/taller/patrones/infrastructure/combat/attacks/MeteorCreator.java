package com.taller.patrones.infrastructure.combat.attacks;

import com.taller.patrones.domain.Attack;

public class MeteorCreator implements CombatAttackCreator {
    @Override
    public Attack getAttack() {
        return new Attack("Meteor", 120, Attack.AttackType.SPECIAL);
    }
}
