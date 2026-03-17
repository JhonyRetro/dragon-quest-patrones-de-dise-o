package com.taller.patrones.domain;

import com.taller.patrones.infrastructure.combat.logs.EventPublisher;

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
