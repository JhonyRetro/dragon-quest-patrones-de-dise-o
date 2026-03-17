package com.taller.patrones.infrastructure.combat.attacks;

import com.taller.patrones.domain.SimpleAttack;

public interface CombatAttackCreator {
    SimpleAttack getAttack();
}
