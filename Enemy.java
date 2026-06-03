public class Enemy {


private String name;
private int health;
private int damage;
private Enemy enemy;


public Enemy(String name, int health, int damage){
this.name = name;
this.health = health;
this.damage = damage;
}
//Enemy get-set
public void getEnemy(Enemy enemy){
this.enemy = enemy;
}
public Enemy setEnemy(){
return enemy;
}
public String toString(){
return "Enemy Name: " + name + " Health: " + health + " Damage: " + damage; 
}
public void takeDamage(int damage){
health = health - damage;
}
public boolean isAlive(){
if(health > 0){
return true;
}
else{
return false;
}
}
}
