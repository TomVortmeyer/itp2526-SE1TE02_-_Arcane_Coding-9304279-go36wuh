package de.tum.cit.aet;

/**
 * <h2>Task 1.1: Spell Class</h2>
 * <p>
 * Implement a generic class <code>Spell&lt;T&gt;</code> with the following attributes:
 * </p>
 * <ul>
 *   <li><code>SpellType spellType</code> - The type of the spell.</li>
 *   <li><code>int potency</code> - The potency of the spell.</li>
 *   <li><code>T spellCaster</code> - The caster of the spell.</li>
 * </ul>
 * <p>
 * The class must provide:
 * </p>
 * <ul>
 *   <li>A constructor that takes only <code>spellType: SpellType</code> as an argument and initializes the <code>potency</code> to <code>0</code> (<code>spellCaster</code> stays null).</li>
 *   <li>Getters and setters for all attributes (the setter for spellCaster will be done in Task 2.1).</li>
 *   <li>A method: <code>Spell&lt;T&gt; setSpellCaster(T caster)</code>. This is also a setter but with a special body that will be implemented later.</li>
 *   <li>A static method: <code>static &lt;T&gt; boolean isSpellSuccessful(Spell&lt;T&gt; spell, int threshold)</code></li>
 * </ul>
 */
public class Spell<T>{

private int potency;
private T spellCaster;
private SpellType spellType;

public Spell(SpellType spellType){
   this.spellType = spellType;
   this.potency = 0;
}

public int getPotency(){
   return potency;
}

public void setPotency(){
   this.potency = potency;
}

public T getSpellCaster(){
   return spellCaster;
}

public void setSpellCaster(T spellCaster){
   this.spellCaster = spellCaster;
}

public SpellType getSpellType(){
   return spellType;
}

public void setSpellType(SpellType spellType){
   this.spellType = spellType;



    /**
     * <h2>Task 2.1: setSpellCaster Method</h2>
     * <p>
     * Implement this method to perform the following actions:
     * </p>
     * <ul>
     *   <li>Assign the provided <code>T caster</code> to the <code>spellCaster</code> attribute.</li>
     *   <li>If the provided <code>caster</code> is not null, initialize the spell's potency by calling
     *       <code>getDefaultPotency()</code> on the associated <code>spellType</code>.</li>
     * </ul>
     *
     * @param caster the spell caster to be assigned.
     * @return the updated <code>Spell&lt;T&gt;</code> instance.
     */
    
    /**
     * <h2>Task 2.2: isSpellSuccessful Method</h2>
     * <p>
     * This generic static method determines whether a <code>spell</code> is considered successful.
     * A spell is successful if its potency is greater than or equal to the specified threshold.
     * </p>
     * @param spell the <code>Spell&lt;T&gt;</code> instance to evaluate.
     * @param threshold the minimum <code>int</code> potency required for success.
     * @return true if the spell is successful; false otherwise (or the spell is null).
     */
}


