package com.taller.patrones.infrastructure.combat.logs;

import com.taller.patrones.domain.Attack;
import com.taller.patrones.domain.Character;

public interface EventListener {
    void updateDamage(String battleId, Character attacker, Character defender, int damage, Attack attack);
}
