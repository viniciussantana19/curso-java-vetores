package model.entities;

public class Locador {

    private String name;
    private String email;
    private Integer room;

    public Locador(String name, String email, Integer room) {
        this.name = name;
        this.email = email;
        this.room = room;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public Integer getRoom() {
        return room;
    }

    @Override
    public String toString() {
        return "Room: " + room
                + ", Name: " + name
                + ", Email: " + email;
    }
}