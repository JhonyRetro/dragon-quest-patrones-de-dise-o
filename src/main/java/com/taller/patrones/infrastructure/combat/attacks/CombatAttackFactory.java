package com.taller.patrones.infrastructure.combat.attacks;

import com.taller.patrones.domain.SimpleAttack;

/**
 * No los llames Creator, llamalos Factory, así se entiende mejor
 */
public interface CombatAttackFactory {
    SimpleAttack getAttack();
}
