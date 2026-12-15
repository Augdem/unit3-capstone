public class Character {
private String Name;
private String Class;
private int Age;
private int Level;
private double Strength;
private double Attack;
private double Defense;
private int Magic;
private boolean Intact;
private CharacterItem charItem;
private int characterCount;


public Character() {
this.Name =  "Nameless";
this.Class = "Classless";
this.Age = 21;
this.Level = 1;
this.Strength = 20;
this.Attack = 2.1;
this.Defense = 2.1;
this.Magic = 0;
this.Intact = true;
this.charItem = null;
characterCount++;
}

public Character(String Name, String Class, CharacterItem charItem) {
this.Name = Name;
this.Class = Class;
this.Age = 21;
this.Level = 1;
this.Strength = 20;
this.Attack = 2.1;
this.Defense = 2.1;
this.Magic = 0;
this.Intact = true;
this.charItem = charItem;
characterCount++;
}

public Character(String Name, String Class, int Age, int Level, double Strength,  double Attack, double Defense, int Magic, boolean Intact, CharacterItem charItem) 
{
this.Name = Name;
this.Class = Class;
this.Age = Age;
this.Level = Level;
this.Strength = Strength;
this.Attack = Attack;
this.Defense = Defense;
this.Magic = Magic;
this.Intact = Intact;
this.charItem = charItem;
characterCount++;
}

public String getName() {
return Name;
}
public void setName(String newName) {
this.Name = newName;
}

public double getStrength() {
return Strength;
}
public void setStrength(double newStrength) {
this.Strength = newStrength;
}

public void healChar() {
this.Strength += this.Magic;
}


}


