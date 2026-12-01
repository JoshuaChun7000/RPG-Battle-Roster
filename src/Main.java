import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class Main {

    private static void useAllSpecialAbilities(ArrayList<Combatant> party,
                                               Mage mage, Knight knight, Rogue rogue,
                                               Healer healer, Jester jester,
                                               ArrayList<Specialist> coolPeople,
                                               basicCombatant enemy) {
        regenAll(mage, knight, rogue, healer, jester);
        Debugging.everyoneUseSpecialAbility1(coolPeople, enemy);
        Debugging.doTheThing(1);

        regenAll(mage, knight, rogue, healer, jester);
        Debugging.everyoneUseSpecialAbility2(coolPeople, enemy);
        Debugging.doTheThing(1);

        regenAll(mage, knight, rogue, healer, jester);
        Debugging.everyoneUseSpecialAbility3(coolPeople, enemy);
        Debugging.doTheThing(1);

        for (int i = 1; i < 10; i++) {
            Debugging.everyoneLevelUpSecretly(party, enemy);
        }
        Debugging.showEveryoneStats(party, enemy);
    }

    private static void regenAll(Mage mage, Knight knight, Rogue rogue,
                                 Healer healer, Jester jester) {
        Debugging.doTheThing(1);
        while (mage.getMana() < mage.getMaxMana()) {
            mage.regenerateMana();
        }
        while (knight.getStamina() < knight.getMaxStamina()) {
            knight.regenerateStamina();
        }
        while (rogue.getStealth() < rogue.getMaxStealth()) {
            rogue.regenerateStealth();
        }
        while (healer.getHealing() < healer.getMaxHealing()) {
            healer.regenerateHealing();
        }
        jester.rollLuck();
    }

    public static void main(String[] args) throws IOException {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();

        ArrayList<Combatant> party = new ArrayList<>();
        ArrayList<Specialist> coolPeople = new ArrayList<>();

        basicCombatant enemy = new basicCombatant("Test Dummy",
                100, 1, 100, false, false, false, "Basic");

        Mage mage = new Mage("Mage", 100, 100, 100, 1, 100, 25,
                false, false, false, "mage");
        Knight knight = new Knight("Knight", 100, 100, 1, 3, 3, 1,
                false, false, false, "knight");
        Rogue rogue = new Rogue("Rogue", 100, 1, 100, 0, 25,
                false, false, false, "rogue");
        Healer healer = new Healer("Healer", 100, 100, 3, 1, 3,
                false, false, false, "healer");
        Jester jester = new Jester("Jester", 100, 100, 0, 1,
                false, false, false, "jester");

        // Add characters to the lists
        party.add(mage);
        party.add(knight);
        party.add(rogue);
        party.add(healer);
        party.add(jester);

        coolPeople.add(mage);
        coolPeople.add(knight);
        coolPeople.add(rogue);
        coolPeople.add(healer);
        coolPeople.add(jester);

        // === Testing sequence ===
        Debugging.everyoneAttackEnemy(party, enemy);
        Debugging.doTheThing(1);
        Debugging.enemyAttackEveryone(party, enemy);
        Debugging.doTheThing(1);
        Debugging.everyoneLevelUp(party, enemy);
        Debugging.doTheThing(1);
        Debugging.killEveryone(party, enemy);
        Debugging.rezEveryone(party, enemy);
        Debugging.everyoneLevelUp(party, enemy);
        Debugging.buffEveryone(party, enemy);
        Debugging.everyoneAttackEnemy(party, enemy);
        Debugging.doTheThing(1);
        Debugging.enemyAttackEveryone(party, enemy);
        Debugging.doTheThing(1);
        Debugging.doTheThing(2);
        Debugging.showEveryoneStats(party, enemy);

        useAllSpecialAbilities(party, mage, knight, rogue, healer, jester, coolPeople, enemy);
        Debugging.rezEveryone(party, enemy);
        Debugging.doTheThing(2);

        useAllSpecialAbilities(party, mage, knight, rogue, healer, jester, coolPeople, enemy);
        Debugging.rezEveryone(party, enemy);
        Debugging.doTheThing(2);

        useAllSpecialAbilities(party, mage, knight, rogue, healer, jester, coolPeople, enemy);
        Debugging.rezEveryone(party, enemy);
        Debugging.doTheThing(2);

        System.out.println(System.getProperty("user.dir"));
        Debugging.everyoneLevelUp(party, enemy);

        // === Save final state as JSON (no CSV) ===
        String partyJson = gson.toJson(party);
        try (FileWriter jsonWriter = new FileWriter("party.json")) {
            jsonWriter.write(partyJson);
        }

        System.out.println("Party saved to party.json");
    }
}