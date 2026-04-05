package com.taller.patrones.interfaces.rest;

import com.taller.patrones.domain.Battle;
import com.taller.patrones.domain.Character;

import java.util.Map;

/**
 * No lo llames Json, parece que es capaz de adaptar cualquier tipo de json y no es así.
 * <p>
 * El resto bien
 */
public class JSONToBattleAdapter {
    private final Map<String, Object> jsonBody;

    public JSONToBattleAdapter(Map<String, Object> jsonBody) {
        this.jsonBody = jsonBody;
    }

    public Battle JSONToBattle() {
        return new Battle(parseFighterOne(), parseFighterTwo());
    }

    private Character parseFighterOne() {
        String fighter1Name = (String) jsonBody.getOrDefault("fighter1_name", "Héroe");
        int fighter1Hp = ((Number) jsonBody.getOrDefault("fighter1_hp", 150)).intValue();
        int fighter1Atk = ((Number) jsonBody.getOrDefault("fighter1_atk", 25)).intValue();
        return new Character.Builder().name(fighter1Name).hp(fighter1Hp).attack(fighter1Atk).defense(15).speed(20)
                .build();
    }

    private Character parseFighterTwo() {
        String fighter2Name = (String) jsonBody.getOrDefault("fighter2_name", "Dragón");
        int fighter2Hp = ((Number) jsonBody.getOrDefault("fighter2_hp", 120)).intValue();
        int fighter2Atk = ((Number) jsonBody.getOrDefault("fighter2_atk", 30)).intValue();
        return new Character.Builder().name(fighter2Name).hp(fighter2Hp).attack(fighter2Atk).defense(10).speed(15)
                .build();
    }
}
