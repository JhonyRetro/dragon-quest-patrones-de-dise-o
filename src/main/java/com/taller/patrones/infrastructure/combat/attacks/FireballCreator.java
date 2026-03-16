package com.taller.patrones.infrastructure.combat.attacks;

import com.taller.patrones.domain.Attack;

public class FireballCreator implements CombatAttackCreator {
    @Override
    public Attack getAttack() {
        return new Attack("Fireball", 80, Attack.AttackType.SPECIAL);
    }
}