public class CharacterItem {
private String Name;
private String Type;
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
this.Type = "Sword";
this.Age = 10;
this.Level = 5;
this.Strength = 20;
this.Attack = 9.4;
this.Defense = 1.5;
this.Magic = 0;
this.Intact = true;
}

public CharacterItem(String Name, String Type) {
this.Name = Name;
this.Type = Type;
this.Age = 5;
this.Level = 2;
this.Strength = 10;
this.Attack = 3.2;
this.Defense = 0.4;
this.Magic =1;
this.Intact = true;
}

public CharacterItem(String Name, String Type, int Age, int Level, double Strength, double Attack, double Defense, int Magic, boolean Intact) {
this.Name = Name;
this.Type = Type;
this.Age = Age;
this.Level = Level;
this.Strength = Strength;
this.Attack = Attack;
this.Defense = Defense;
this.Magic = Magic;
this.Intact = Intact;
}


public String toString() {
return "\n" + "Item Name: " + Name + " | Item Type: " + Type + " | Item Age: " + Age  + "\n"
+ "Item Level: " + Level + " | Item Strength: " + Strength + " | Item Attack " + Attack + "\n"
+ "Item Defense: " + Defense + " | Item Magic " + Magic + " | Intact: " + Intact + "\n";

}


}


