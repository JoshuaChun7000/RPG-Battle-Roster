import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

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
        Scanner input = new Scanner(System.in);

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

        // Initialize party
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

        boolean running = true;

        while (running) {
            System.out.println("\n===== RPG BATTLE ROSTER =====");
            System.out.println("1. Everyone attacks enemy");
            System.out.println("2. Enemy attacks everyone");
            System.out.println("3. Level up everyone");
            System.out.println("4. Kill everyone");
            System.out.println("5. Revive everyone");
            System.out.println("6. Buff everyone");
            System.out.println("7. Use all special abilities");
            System.out.println("8. Show everyone stats");
            System.out.println("9. Save party to JSON");
            System.out.println("10. Exit");
            System.out.print("\nChoose an option: ");

            if (!input.hasNextInt()) {
                System.out.println("Invalid input. Enter a number.");
                input.nextLine();
                continue;
            }

            int choice = input.nextInt();

            switch (choice) {
                case 1:
                    Debugging.everyoneAttackEnemy(party, enemy);
                    break;

                case 2:
                    Debugging.enemyAttackEveryone(party, enemy);
                    break;

                case 3:
                    Debugging.everyoneLevelUp(party, enemy);
                    break;

                case 4:
                    Debugging.killEveryone(party, enemy);
                    break;

                case 5:
                    Debugging.rezEveryone(party, enemy);
                    break;

                case 6:
                    Debugging.buffEveryone(party, enemy);
                    break;

                case 7:
                    useAllSpecialAbilities(party, mage, knight,
                            rogue, healer, jester, coolPeople, enemy);
                    break;

                case 8:
                    Debugging.showEveryoneStats(party, enemy);
                    break;

                case 9:
                    String partyJson = gson.toJson(party);

                    try (FileWriter jsonWriter = new FileWriter("party.json")) {
                        jsonWriter.write(partyJson);
                    }

                    System.out.println("Party saved to party.json");
                    break;

                case 10:
                    running = false;
                    System.out.println("Exiting RPG Battle Roster...");
                    break;

                default:
                    System.out.println("Invalid option. Choose 1-10.");
            }

            if (running) {
                Debugging.doTheThing(1);
            }
        }

        input.close();
    }
}