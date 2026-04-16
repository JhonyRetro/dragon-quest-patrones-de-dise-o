package com.taller.patrones.domain;

import com.taller.patrones.infrastructure.combat.logs.EventPublisher;

public class AttackCommand extends Command {
    private final Character attacker;
    private final Character defender;
    private final SimpleAttack attack;
    private final int lastDamage;
    private final String lastTarget;
    private int damage;
    private boolean battleFinished;

    public AttackCommand(String battleId, Battle battle, Character attacker, Character defender, SimpleAttack attack,
                         int damage, EventPublisher eventPublisher) {
        super(battleId, battle, eventPublisher);
        this.attacker = attacker;
        this.defender = defender;
        this.attack = attack;
        this.damage = damage;
        this.lastDamage = battle.getLastDamage();
        this.lastTarget = battle.getLastDamageTarget();
        this.battleFinished = battle.isFinished();
    }

    @Override
    public void execute() {
        defender.takeDamage(this.damage);
        String target = defender == battle.getPlayer() ? "player" : "enemy";
        battle.setLastDamage(damage, target);
        battle.log(attacker.getName() + " usa " + attack.getName() + " y hace " + damage + " de daño a " +
                defender.getName());
        eventPublisher.notifyDamage(this.battleId, this.attacker, this.defender, this.damage, this.attack); // Bien
        battle.switchTurn();
        if (!defender.isAlive()) {
            battle.finish(attacker.getName());
        }
    }

    @Override
    public void undo() { // Bieeen
        defender.heal(this.damage);
        battle.switchTurn();
        battle.setLastDamage(this.lastDamage, this.lastTarget);
        if (battleFinished) {
            battle.resume();
        }
    }
}
