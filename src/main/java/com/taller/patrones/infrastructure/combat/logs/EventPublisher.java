package com.taller.patrones.infrastructure.combat.logs;

import com.taller.patrones.domain.Attack;
import com.taller.patrones.domain.Character;

import java.util.List;

public class EventPublisher {
    private final List<EventListener> listeners;

    public EventPublisher(EventListener... listeners) {
        this.listeners = List.of(listeners);
    }

    public void notifyDamage(String battleId, Character attacker, Character defender, int damage, Attack attack) {
        for (EventListener listener : listeners) {
            listener.updateDamage(battleId, attacker, defender, damage, attack);
        }
    }

}
