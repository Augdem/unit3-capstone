# Design explanation

**Why is this topic personal or humorous to you?**
This topic is personal to me because through pop culture I heard of properties like DnD.  
I do not play this game, but I did like the idea of complexity emerging from two similarly simple
objects making a more complex unit in their pairing.

**What does each class represent and why does the primary class contain an object of the second class?**
The Character class represents a character, a unit that has properties like Strength (health), Attack, or
Defense. Items have similar properties, but under different contexts. Broadswords would be a Type, and
could be put into consideration for any fantastical calculations for swinging that broadsword.

**What defaults does your no-argument constructor use, and why?**
My no-argument constructors uses defaults that you could expect for the average Character, such as
Intact being set to true, basically saying they are alive. Magic is set to 0, as that is a rare skill.

**What is the purpose of your third constructor? Which arguments does it accept?**

**How do you ensure the creation counter increases exactly once per object?**
I increase characterCount by one with thee ++ incrementor.

**What does your tester demonstrate?**
It demonstrates how values may be reassigned and displayed with more compact methods and classes.