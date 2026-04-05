package com.taller.patrones.infrastructure.combat.logs;

import com.taller.patrones.domain.Character;
import com.taller.patrones.domain.SimpleAttack;

/**
 * Yo lo entendí de otra forma, un listener para notificar daños, cmabios de turno y final de partida a distintas
 * plataformas. Pero lo tuyo está bien ejecutado:
 * <p>
 * https://github.com/AnaGciaSchz/dragon-quest-patrones/blob/solucion-ana/src/main/java/com/taller/patrones/domain/BattleEventListener.java
 */
public interface EventListener {
    void updateDamage(String battleId, Character attacker, Character defender, int damage, SimpleAttack attack);
}
