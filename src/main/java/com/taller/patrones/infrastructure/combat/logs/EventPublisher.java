package com.taller.patrones.infrastructure.combat.logs;

import com.taller.patrones.domain.Character;
import com.taller.patrones.domain.SimpleAttack;

import java.util.List;

public class EventPublisher {
    private final List<EventListener> listeners;

    public EventPublisher(EventListener... listeners) {
        this.listeners = List.of(listeners);
    } // Y cómo añades
    // un nuevo listener cuando ya creaste la lista? Está bien tener métodos para añadir y eliminar listeners

    public void notifyDamage(String battleId, Character attacker, Character defender, int damage, SimpleAttack attack) {
        for (EventListener listener : listeners) {
            listener.updateDamage(battleId, attacker, defender, damage, attack);
        }
    }

}
