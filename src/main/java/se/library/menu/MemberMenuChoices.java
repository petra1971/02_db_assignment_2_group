package se.library.menu;

import se.library.dao.MemberDAO;
import se.library.impl.MemberImpl;
import se.library.model.Member;
import se.library.util.DbConnection;

import java.util.List;
import java.util.Scanner;

public class MemberMenuChoices {

    private final Scanner scanner = new Scanner(System.in);
    private final MemberDAO memberImpl;


    public MemberMenuChoices() {

        DbConnection dbConnection = new DbConnection();
        memberImpl = new MemberImpl(
                dbConnection.getURL(),
                dbConnection.getUSER(),
                dbConnection.getPASSWORD()


        );


    }



    public void CreateMember() {
        System.out.println("Skriv namn: ");
        String name = scanner.nextLine();

        System.out.println("Skriv adress: ");
        String adress = scanner.nextLine();

        System.out.println("Skriv e-post: ");
        String email = scanner.nextLine();

        System.out.println("Skriv mobilnummer: ");
        String mobil = scanner.nextLine();

        Member newMember = new Member(name, adress, email, mobil);
        memberImpl.create(newMember);
        System.out.println("Ny medlem tillagd: " + name);


    }

    public void listAllMembers() {

        List<Member> members = memberImpl.findAll();

        if (members.isEmpty()) {
            System.out.println("Inga medlemmar i databasen ");
        } else System.out.println("Alla medlemmar: ");
        for (Member member : members) {
            System.out.println(member);
        }
    }

    public void findMemberById() {

        System.out.print("Skriv medlems ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();


        Member member = memberImpl.findById(id);
        if (member != null) {
            System.out.println("Listad medlem: " + member);
        } else {
            System.out.println("Ingen medlem med ID hittades: " + id);
        }


    }

    public void updateMember() {
        System.out.print("Skriv ID för medlemmen du vill ändra: ");
        int id = scanner.nextInt();
        scanner.nextLine();


        System.out.print("Nytt namn: ");
        String name = scanner.nextLine();


        System.out.print("Ny adress: ");
        String address = scanner.nextLine();



        System.out.print("Ny e-post: ");
        String email = scanner.nextLine();


        System.out.print("Nytt mobilnummer: ");
        String mobile = scanner.nextLine();

        Member updated = new Member(id, name, address, email, mobile);
        boolean success = memberImpl.update(updated, id);

        if (success) {
            System.out.println("Medlem ändrad!");
        }
        else {
            System.out.println("Misslyckades med att ändra medlemmen.");
        }
    }

    public void deleteMember(){

        System.out.print("Skriv ID för medlemmen du vill ta bort: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        boolean success = memberImpl.delete(id);

        if (success) {
            System.out.println("Medlem borttagen.");
        } else {
            System.out.println("Ingen medlem med ID hittades: " + id);
        }
    }


    public void runMemberMenu() {
        boolean running = true;

        while (running) {
            System.out.println("""
            ==== Medlemsmeny ====
            1. Skapa ny medlem
            2. Lista alla medlemmar
            3. Hitta medlem via ID
            4. Uppdatera medlem
            5. Ta bort medlem
            0. Tillbaka till huvudmenyn
            ======================
            """);

            System.out.print("Välj ett alternativ: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // rensar buffert

            switch (choice) {
                case 1 -> CreateMember();
                case 2 -> listAllMembers();
                case 3 -> findMemberById();
                case 4 -> updateMember();
                case 5 -> deleteMember();
                case 0 -> running = false;
                default -> System.out.println("Ogiltigt val, försök igen.");
            }
        }
    }



}