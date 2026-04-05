package com.taller.patrones.infrastructure.combat.attacks;

import com.taller.patrones.domain.AttackType;
import com.taller.patrones.domain.SimpleAttack;

/**
 * No los llames Creator, llamalos Factory, así se entiende mejor
 */
public class PoisonStingFactory implements CombatAttackFactory {
    @Override
    public SimpleAttack getAttack() {
        return new SimpleAttack("Poison Sting", 20, AttackType.STATUS);
    }
}
