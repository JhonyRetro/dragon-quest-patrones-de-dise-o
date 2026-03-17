package com.taller.patrones.infrastructure.combat.attacks;

import com.taller.patrones.domain.AttackType;
import com.taller.patrones.domain.SimpleAttack;

public class SlashCreator implements CombatAttackCreator {
    @Override
    public SimpleAttack getAttack() {
        return new SimpleAttack("Slash", 55, AttackType.NORMAL);
    }
}
