public class CharacterItem {
private String Name;
private String Class;
private int Age;
private int Level;
private double Strength;
private double Attack;
private double Defense;
private int Magic;
private boolean Intact;
private static int characterCount;


public CharacterItem() {
this.Name =  "Dream Maker";
this.Class = "Sword";
this.Age = 10;
this.Level = 5;
this.Strength = 20;
this.Attack = 9.4;
this.Defense = 1.5;
this.Magic = 0;
this.Intact = true;
}


public String toString() {
return "Item Name: " + Name + " | Item Class: " + Class + " | Item Age: " + Age
+ " | Item Level: " + Level + " | Item Strength: " + Strength + " | Item Attack " + Attack
+ " | item Defense: " + Defense + " | Item Magic " + Magic + " | Intact: " + Intact;

}


}


