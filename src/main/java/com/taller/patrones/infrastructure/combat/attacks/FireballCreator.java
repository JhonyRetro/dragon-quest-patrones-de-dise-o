package com.taller.patrones.infrastructure.combat.attacks;

import com.taller.patrones.domain.AttackType;
import com.taller.patrones.domain.SimpleAttack;

public class FireballCreator implements CombatAttackCreator {
    @Override
    public SimpleAttack getAttack() {
        return new SimpleAttack("Fireball", 80, AttackType.SPECIAL);
    }
}