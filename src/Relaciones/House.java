package Relaciones;

public class House {
    private Room room; // Relación fuerte, composición
    private Door door; // Relación fuerte, composición
    private Owner owner; // Relación débil, asociación

    public House(Room room, Door door, Owner owner) {
        this.room = room;
        this.door = door;
        this.owner = owner;
    }

    @Override
    public String toString() {
        return "House{" +
                "room=" + room +
                ", door=" + door +
                ", owner=" + owner +
                '}';
    }
}
