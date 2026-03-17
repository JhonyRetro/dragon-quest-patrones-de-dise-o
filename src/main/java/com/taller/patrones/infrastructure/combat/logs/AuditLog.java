package com.taller.patrones.infrastructure.combat.logs;

import com.taller.patrones.domain.SimpleAttack;
import com.taller.patrones.domain.Character;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class AuditLog implements EventListener {
    private final ArrayList<String> audit = new ArrayList<>();

    @Override
    public void updateDamage(String battleId, com.taller.patrones.domain.Character attacker, Character defender, int damage, SimpleAttack attack) {
        String message = "Audit: " + formattedTimestamp() + " - " + battleId + " - " +
                attacker.getName() + " -> " + defender.getName() + " - " +
                attack.getName() + " - " + damage + " de daño";
        audit.add(message);
    }

    private String formattedTimestamp() {
        return LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_TIME);
    }
}
