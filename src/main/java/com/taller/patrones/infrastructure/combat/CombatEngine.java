package com.taller.patrones.infrastructure.combat;

import com.taller.patrones.domain.SimpleAttack;
import com.taller.patrones.domain.Character;
import com.taller.patrones.infrastructure.combat.attacks.AttackFactory;
import com.taller.patrones.infrastructure.combat.damageStrategy.*;

/**
 * Motor de combate. Calcula daño y crea ataques.
 * <p>
 * Nota: Esta clase crece cada vez que añadimos un ataque nuevo o un tipo de daño distinto.
 */
public class CombatEngine {
    private final AttackFactory attackFactory = new AttackFactory();
    /**
     * Crea un ataque a partir de su nombre.
     * Cada ataque nuevo requiere modificar este método.
     */
    public SimpleAttack createAttack(String name) {
        return attackFactory.createAttack(name);
    }

    /**
     * Calcula el daño según el tipo de ataque.
     * Cada fórmula nueva (ej. crítico, veneno con tiempo) requiere modificar este switch.
     */
    public int calculateDamage(Character attacker, Character defender, SimpleAttack attack) {
        return switch (attack.getType()) {
            case NORMAL -> {
                yield new NormalDamage().calculateDamage(attacker, defender, attack);
            }
            case SPECIAL -> {
                yield new SpecialDamage().calculateDamage(attacker, defender, attack);
            }
            case STATUS -> {
                yield new StatusDamage().calculateDamage(attacker, defender, attack);
            }
            case CRITICAL -> {
                yield new CriticalDamage().calculateDamage(attacker, defender, attack);
            }
            default -> {
                yield 0;
            }
        };
    }
}
