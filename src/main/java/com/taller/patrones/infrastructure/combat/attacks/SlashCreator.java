package com.taller.patrones.infrastructure.combat.attacks;

import com.taller.patrones.domain.Attack;

public class SlashCreator implements CombatAttackCreator {
    @Override
    public Attack getAttack() {
        return new Attack("Slash", 55, Attack.AttackType.NORMAL);
    }
}
