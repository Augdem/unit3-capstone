public class CharacterTester {

public static void main(String[] args) {

CharacterItem D1 = new CharacterItem("Demonic Damascus Dagger", "Dagger");
CharacterItem D2 = new CharacterItem("Dinky Dagger", "Dagger");
Character H1 = new Character();
Character H2 = new Character("Bogfried", "Barbarian", 21, 10, 8.4, 10.2, 5.4, 1, true, D1);
Character V1 = new Character("Ezabar the Devilish", "Necromancer", D1);
H2.setCharItem(D2);
System.out.println(H1);
System.out.println(H2);
System.out.println(V1);

}

}

