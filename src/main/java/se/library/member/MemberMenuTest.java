package se.library.member;
import se.library.menu.MemberMenuChoices;

import java.util.Scanner;


public class MemberMenuTest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        MemberMenuChoices memberMenu = new MemberMenuChoices();

        boolean running = true;



        while (running) {
            System.out.println("""
                ==== Medlemsmeny ====
                1. Skapa ny medlem
                2. Lista alla medlemmar
                3. Hitta medlem via ID
                4. Uppdatera medlem
                5. Ta bort medlem
                0. Avsluta
                ======================
                """);

            System.out.print("Välj ett alternativ: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // rensar buffert

            switch (choice) {
                case 1 -> memberMenu.CreateMember();
                case 2 -> memberMenu.listAllMembers();
                case 3 -> memberMenu.findMemberById();
                case 4 -> memberMenu.updateMember();
                case 5 -> memberMenu.deleteMember();
                case 0 -> {
                    System.out.println("Avslutar...");
                    running = false;
                }
                default -> System.out.println("Ogiltigt val försök igen.");
            }
        }
    }

    }

