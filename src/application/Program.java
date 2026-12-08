package application;

import model.entities.Locador;

import java.util.Scanner;

public class Program {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Locador[] rooms = new Locador[10];

        System.out.print("How many rooms will be rented? ");
        int quantity = sc.nextInt();

        if (quantity < 0 || quantity > rooms.length) {
            System.out.println("Invalid quantity!");
            sc.close();
            return;
        }

        for (int i = 0; i < quantity; i++) {

            System.out.println("\nRent #" + (i + 1));

            sc.nextLine();

            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("Email: ");
            String email = sc.nextLine();

            System.out.print("Room number (0-9): ");
            int room = sc.nextInt();

            if (room < 0 || room >= rooms.length) {
                System.out.println("Invalid room number!");
                i--;
                continue;
            }

            if (rooms[room] != null) {
                System.out.println("Room already occupied!");
                i--;
                continue;
            }

            rooms[room] = new Locador(name, email, room);
        }

        System.out.println("\nBusy rooms:");

        for (Locador loc : rooms) {
            if (loc != null) {
                System.out.println(loc);
            }
        }

        sc.close();
    }
}