package com.taller.patrones.infrastructure.combat.attacks;

import com.taller.patrones.domain.Attack;

public class ThunderCreator implements CombatAttackCreator {
    @Override
    public Attack getAttack() {
        return new Attack("Thunder", 90, Attack.AttackType.SPECIAL);
    }
}
