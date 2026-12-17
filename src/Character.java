public class Character {
private String Name;
private String Type;
private int Age;
private int Level;
private double Strength;
private double Attack;
private double Defense;
private int Magic;
private boolean Intact;
private CharacterItem charItem;
private static int characterCount;


public Character() {
this.Name =  "Nameless";
this.Type = "Typeless";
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

public Character(String Name, String Type, CharacterItem charItem) {
this.Name = Name;
this.Type = Type;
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

public Character(String Name, String Type, int Age, int Level, double Strength, double Attack, double Defense, int Magic, boolean Intact, CharacterItem charItem) 
{
this.Name = Name;
this.Type = Type;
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

public String getType() {
return Type;
}
public void setType(String newType) {
this.Type = newType;
}

public int getAge() {
return Age;
}
public void setAge(int newAge) {
this.Age = newAge;
}

public int getLevel() {
return Level;
}
public void setLevel(int newLevel) {
this.Level = newLevel;
}

public double getStrength() {
return Strength;
}
public void setStrength(double newStrength) {
this.Strength = newStrength;
}

public double getAttack() {
return Attack;
}
public void setAttack(double newAttack) {
this.Attack = newAttack;
}

public double getDefense() {
return Defense;
}
public void setDefense(double newDefense) {
this.Defense = newDefense;
}

public int getMagic() {
return Magic;
}
public void setMagic(int newMagic) {
this.Magic = newMagic;
}

public boolean getIntact() {
return Intact;
}
public void setIntact(boolean newIntact) {
this.Intact = newIntact;
}


public CharacterItem getCharItem() {
return charItem;
}
public void setCharItem(CharacterItem newCharItem) {
charItem = newCharItem;
}


public static int getCharacterCount() { 
return characterCount;
}
public static void setCharacterCount(int newCharacterCount) { 
characterCount = newCharacterCount;
}


public String toString() {
return "Character Name: " + Name + " | Character Type: " + Type + " | Character Age: " + Age + "/n" + 
"Character Level: " + Level + " | Character Strength: " + Strength + " | Character Attack " + Attack + "/n" + 
"Character Defense: " + Defense + " | Character Magic " + Magic + " | Intact: " + Intact + "/n" + 
"Character Item: " + charItem;

}

}




