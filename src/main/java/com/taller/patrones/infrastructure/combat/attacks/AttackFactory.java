package com.taller.patrones.infrastructure.combat.attacks;

import com.taller.patrones.domain.Attack;

import java.util.HashMap;

public class AttackFactory {
    private final HashMap<String, Attack> attacks;
    public AttackFactory() {
        this.attacks = new HashMap<>()
        {{
            put("FIREBALL", new FireballCreator().getAttack());
            put("ICE_BEAM", new IceBeamCreator().getAttack());
            put("METEOR", new MeteorCreator().getAttack());
            put("POISON_STING", new PoisonStingCreator().getAttack());
            put("SLASH", new SlashCreator().getAttack());
            put("TACKLE", new TackleCreator().getAttack());
            put("THUNDER", new ThunderCreator().getAttack());
        }};
    }
    public Attack createAttack(String name) {
        String n = name != null ? name.toUpperCase() : "";
        return this.attacks.getOrDefault(n, new DefaultAttackCreator().getAttack());
    }

}
