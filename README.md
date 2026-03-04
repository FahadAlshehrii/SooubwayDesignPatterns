## Approach 1: The Subclass Explosion (One Class per Combo)


* **How it works:** You create a brand new, specific subclass for every single possible combination of a sandwich and a topping. 
* **Examples:** This means you end up hardcoding highly specific classes like `ChickenWithKetchup`, `SteakWithCheese`, or `TunaWithSriracha`.
* **The Catch:** This turns into a massive headache for code maintenance. If the shop adds even one new sauce or changes a bread type, the amount of new subclasses you have to write multiplies exponentially.

---

## Approach 2: The Mega Base Class (Using Boolean Flags)

* **How it works:** You build one massive abstract `Sandwich` base class that holds a true/false boolean variable for every single topping available on the menu (like `hasRanch` or `hasBlueCheese`). The child classes figure out the final cost by calling the parent's `getPrice()` method to tally up all the requested toppings.
* **The Catch:** It is incredibly rigid. Every time a price changes or a topping is added/removed, you are forced to dig into and modify the core base class. Additionally, simple true/false flags make handling custom orders like "double meat" or "extra mayo" practically impossible.

---

## Approach 3: The Decorator Pattern (The Ideal Solution)


* **How it works:** Both the base sandwiches and the extra condiments share and implement the exact same `Sandwich` abstract type or interface. To add a topping, you "wrap" the core sandwich by passing it directly into the condiment's constructor. 
* **The Result:** The main program interacts with the outside layer, assuming it is dealing with a regular sandwich. In reality, it is interacting with a **Condiment Wrapper (Decorator)** that smoothly tacks on its own cost and behavior to the sandwich wrapped inside it.
