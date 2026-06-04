import java.util.Stack;
import java.util.Scanner;
public class Game{
//Player p1 = new Player();
Room entrance = new Room("Entrance, ","A dark dungeon entrance");
Room hallway = new Room("Hallway", "A cold stone hallway");
Room treasure = new Room("Treasure Room", "Gold is everywhere");

private Room currentRoom;
private Stack<Room> history;
private boolean hasKey;

public Game(){
      DGplayer player = new DGplayer("Alex", 100, 25);
        // Build dungeon map first
        entrance.setNorthRoom(hallway);
        hallway.setSouthRoom(entrance);

        hallway.setNorthRoom(treasure);
        treasure.setSouthRoom(hallway);
        //Treasure
        //treasure.setTreasure(true);
       
         //Create stack
         history = new Stack<>();
         //Enemy
         Enemy goblin = new Enemy("Goblin", 30, 5);
         hallway.setEnemy(goblin);
        //Create Randomness
         Random r = new Random();
      int playerattack = r.nextInt(11)+ 10;
      int monsterattack = r.nextInt(16)+ 20;
        // Start player
        currentRoom = entrance;
        Scanner sc = new Scanner(System.in); 
        boolean playing = true;
        hasKey = false;
        while(playing){
        System.out.println(currentRoom);
        if(currentRoom.getEnemy() != null){
        System.out.println("An enemy has appeared!. Defeat Enemy to gain key to treasure room. ");
        System.out.println(currentRoom.getEnemy());        
        player.takeDamage(4);
        System.out.println("Enemy has attacked! Fight Back!");

              
        System.out.println(player.toString());
        
         //System.out.println("You defeated the enemy and found a key!");
         //hasKey = true;
         //currentRoom.setEnemy(null);
        
        
        }
        
        if (currentRoom.getTreasure()) {
        System.out.println("You found the treasure! You win!");
        playing = false;
        }
        else{ 
        System.out.println("Where would you like to go? ");
        String choice = sc.nextLine();       
        if(choice.equalsIgnoreCase("north")){ //north
        if(currentRoom.getNorthRoom() == null){
        System.out.println("There is no room north.");
        }
        else{
        history.push(currentRoom);
        currentRoom = currentRoom.getNorthRoom();
        }
        }
        else if(choice.equalsIgnoreCase("south")){ //south      
        if(currentRoom.getSouthRoom() == null){
        System.out.println("There is no room South.");
        }
        else{
        history.push(currentRoom);
        currentRoom = currentRoom.getSouthRoom();
        }              
        }
        else if(choice.equalsIgnoreCase("back")){
         if(history.empty()){
         System.out.println("No previous room");
         }
         else{
         currentRoom = history.pop();
         }
         }
        else if (choice.equalsIgnoreCase("quit")) {
         playing = false;
         System.out.println("You have left the dungeon.");
         }
         else {
         System.out.println("Invalid command.");
}
}
        
        }
}
         
         

        

}


