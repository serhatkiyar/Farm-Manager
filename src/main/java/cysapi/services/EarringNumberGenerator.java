package cysapi.services;

import cysapi.models.animals.Animal;
import cysapi.models.animals.Genus;

public class EarringNumberGenerator {

    public static synchronized String generate(String genus) {

        if (genus.equals(Genus.COW.getDisplayName())) {
            int next = Animal.getCowCounter() + 1;
            Animal.setCowCounter(next);
            return "TR-" + Genus.COW.getCode() + "-" + next;
        }
        else if (genus.equals(Genus.SHEEP.getDisplayName())) {
            int next = Animal.getSheepCounter() + 1;
            Animal.setSheepCounter(next);
            return "TR-" + Genus.SHEEP.getCode() + "-" + next;
        }
        else if (genus.equals(Genus.GOAT.getDisplayName())) {
            int next = Animal.getGoatCounter() + 1;
            Animal.setGoatCounter(next);
            return "TR-" + Genus.GOAT.getCode() + "-" + next;
        }
        else {
            return "TR-null-0000";
        }
    }

}
