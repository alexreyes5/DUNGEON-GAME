public class Room {

private String name;
private String description;
private Room northRoom;
private Room southRoom;
private boolean hasTreasure;
private Enemy enemy;

public Room(String name, String description){
this.name = name;
this.description = description;
}
// Sets northroom too == Hallway
public void setNorthRoom(Room northRoom){
this.northRoom = northRoom;
}
public Room getNorthRoom(){
return northRoom;
}
// Sets Southroom too == Entrance
public void setSouthRoom(Room southRoom){
this.southRoom = southRoom;
}
public Room getSouthRoom(){
return southRoom;
}
// Treasure getter
public void setTreasure(boolean hasTreasure){
this.hasTreasure = hasTreasure;
}
public boolean getTreasure(){
return hasTreasure;
}
//Enemy get-set
public void setEnemy(Enemy enemy){
this.enemy = enemy;
}
public Enemy getEnemy(){
return enemy;
}
public String toString(){
return "Room: " + name + " " + description;
}

}