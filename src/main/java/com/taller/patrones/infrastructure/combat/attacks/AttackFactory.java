package com.taller.patrones.infrastructure.combat.attacks;

import com.taller.patrones.domain.ComboAttack;
import com.taller.patrones.domain.SimpleAttack;

import java.util.HashMap;

public class AttackFactory {
    private final HashMap<String, SimpleAttack> attacks;

    public AttackFactory() {
        this.attacks = new HashMap<>() {{
            put("FIREBALL", new FireballFactory().getAttack());
            put("ICE_BEAM", new IceBeamFactory().getAttack());
            put("METEOR", new MeteorFactory().getAttack());
            put("POISON_STING", new PoisonStingFactory().getAttack());
            put("SLASH", new SlashFactory().getAttack());
            put("TACKLE", new TackleFactory().getAttack());
            put("THUNDER", new ThunderFactory().getAttack());
        }};
    }

    public SimpleAttack createAttack(String name) { // Bien
        String n = name != null ? name.toUpperCase() : "";
        return this.attacks.getOrDefault(n, new DefaultAttackFactory().getAttack());
    }

    public ComboAttack createCombo(String... attacks) { //No usas esto, y deberías (?) aunque no de esta forma
        ComboAttack comboAttack = new ComboAttack();
        for (String attack : attacks) {
            String n = attack != null ? attack.toUpperCase() : "";
            comboAttack.addAttack(createAttack(n));
        }
        return comboAttack;
    }

}
