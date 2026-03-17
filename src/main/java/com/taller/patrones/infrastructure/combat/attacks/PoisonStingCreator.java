package com.taller.patrones.infrastructure.combat.attacks;

import com.taller.patrones.domain.AttackType;
import com.taller.patrones.domain.SimpleAttack;

public class PoisonStingCreator implements CombatAttackCreator {
    @Override
    public SimpleAttack getAttack() {
        return new SimpleAttack("Poison Sting", 20, AttackType.STATUS);
    }
}
