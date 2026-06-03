public class DGplayer {
private String name;
private int playerhealth;
private int playerdamage;

public DGplayer(String name, int playerhealth, int playerdamage){
this.name = name;
this.playerhealth = playerhealth;
this.playerdamage = playerdamage;
}

public void takeDamage(int damage){
playerhealth = playerhealth - damage;
}
public boolean isAlive(){
if(playerhealth > 0){
return true;
}
else{
return false;
}

}


}
