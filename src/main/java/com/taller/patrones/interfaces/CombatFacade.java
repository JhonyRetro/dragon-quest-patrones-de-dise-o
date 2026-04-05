package com.taller.patrones.interfaces;

import com.taller.patrones.application.BattleService;
import com.taller.patrones.domain.Battle;
import com.taller.patrones.domain.SimpleAttack;
import com.taller.patrones.infrastructure.combat.attacks.AttackFactory;
import com.taller.patrones.interfaces.rest.JSONToBattleAdapter;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CombatFacade {
    public static final List<String> PLAYER_ATTACKS =
            List.of("TACKLE", "SLASH", "FIREBALL", "ICE_BEAM", "POISON_STING", "THUNDER", "METEOR");
    public static final List<String> ENEMY_ATTACKS = List.of("TACKLE", "SLASH", "FIREBALL");
    private final BattleService battleService;
    private final AttackFactory attackFactory;
    private Map<String, SimpleAttack> attacks;

    public CombatFacade() {
        this.battleService = new BattleService();
        this.attackFactory = new AttackFactory();
        this.attacks = new HashMap<>();
        for (String attack : PLAYER_ATTACKS) {
            this.attacks.put(attack, attackFactory.createAttack(attack));
        }
    }

    public BattleService.BattleStartResult startBattle(String playername, String enemyName) {
        return this.battleService.startBattle(playername, enemyName);
    }

    public BattleService.BattleStartResult startBattleFromExternal(Map<String, Object> externalData) {
        var adapter = new JSONToBattleAdapter(externalData);
        return this.battleService.startBattleFromExisting(adapter.JSONToBattle());
    }

    public Battle getBattle(String battleId) {
        return this.battleService.getBattle(battleId);
    }

    public void attack(String battleId, String attackName) {
        Battle battle = this.battleService.getBattle(battleId);
        if (battle != null && !battle.isFinished()) {
            if (battle.isPlayerTurn()) {
                this.battleService.executePlayerAttack(battleId,
                        PLAYER_ATTACKS.get(PLAYER_ATTACKS.indexOf(attackName)));
            } else {
                this.battleService.executeEnemyAttack(battleId, ENEMY_ATTACKS.get(ENEMY_ATTACKS.indexOf(attackName)));
            }
        }
    }

    public void executeEnemyTurn(String battleId) { //
        Battle battle = this.battleService.getBattle(battleId);
        if (battle != null && !battle.isFinished() && !battle.isPlayerTurn()) {
            String attack = ENEMY_ATTACKS.get((int) (Math.random() * ENEMY_ATTACKS.size()));
            this.battleService.executeEnemyAttack(battleId, ENEMY_ATTACKS.get(ENEMY_ATTACKS.indexOf(attack)));
        }
    }

    public void undo() {
        this.battleService.undo();
    }
}
