package com.taller.patrones.infrastructure.combat.attacks;

import com.taller.patrones.domain.ComboAttack;
import com.taller.patrones.domain.SimpleAttack;

import java.util.HashMap;

public class AttackFactory {
    private final HashMap<String, SimpleAttack> attacks;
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
    public SimpleAttack createAttack(String name) {
        String n = name != null ? name.toUpperCase() : "";
        return this.attacks.getOrDefault(n, new DefaultAttackCreator().getAttack());
    }

    public ComboAttack createCombo (String... attacks) {
        ComboAttack comboAttack = new ComboAttack();
        for (String attack : attacks) {
            String n = attack != null ? attack.toUpperCase() : "";
            comboAttack.addAttack(createAttack(n));
        }
        return comboAttack;
    }

}
