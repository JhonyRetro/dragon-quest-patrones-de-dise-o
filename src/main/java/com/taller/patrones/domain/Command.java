package com.taller.patrones.domain;

import com.taller.patrones.infrastructure.combat.logs.EventPublisher;

/**
 * No está mal, en vez de una interfaz usas una clase abstracta, se puede hacer. No sé si me convence el nombre de la clase,
 * muy general
 */
public abstract class Command {
    protected final String battleId;
    protected final Battle battle;
    protected EventPublisher eventPublisher;

    protected Command(String battleId, Battle battle, EventPublisher eventPublisher) {
        this.battleId = battleId;
        this.battle = battle;
        this.eventPublisher = eventPublisher;
    }

    public abstract void execute();

    public abstract void undo();
}
