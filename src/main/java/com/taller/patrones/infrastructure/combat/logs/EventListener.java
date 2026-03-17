package com.taller.patrones.infrastructure.combat.logs;

import com.taller.patrones.domain.SimpleAttack;
import com.taller.patrones.domain.Character;

public interface EventListener {
    void updateDamage(String battleId, Character attacker, Character defender, int damage, SimpleAttack attack);
}
