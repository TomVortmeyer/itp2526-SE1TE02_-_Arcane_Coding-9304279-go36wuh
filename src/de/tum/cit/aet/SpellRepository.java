package de.tum.cit.aet;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * <h2>Task 1.2: SpellRepository Class</h2>
 * <p>
 * Implement a generic class <code>SpellRepository&lt;T&gt;</code> that manages spells. The class should have the following attribute:
 * </p>
 * <ul>
 *  <li><code>Map&lt;SpellType, List&lt;Spell&lt;T&gt;&gt;&gt; spellMap</code> - A map that stores a list of spells for each <code>SpellType</code>.</li>
 * </ul>
 * <p>
 * The class must provide:
 * </p>
 * <ul>
 *   <li>A constructor: <code>SpellRepository()</code> that initializes a new <code>HashMap</code>.</li>
 *   <li>Getter and setter for the <code>spellMap</code>.</li>
 *   <li>A method: <code>void registerSpell(Spell&lt;T&gt; spell)</code></li>
 *   <li>A method: <code>List&lt;Spell&lt;T&gt;&gt; getAllSpells()</code></li>
 * </ul>
 */

    /**
     * <h2>Task 3.1: registerSpell Method</h2>
     * <p>
     * Declare a method with the following header:
     * </p>
     * <pre>
     * void registerSpell(Spell&lt;T&gt; spell)
     * </pre>
     * <p>
     * The method should:
     * </p>
     * <ul>
     *   <li>Throw an <code>IllegalArgumentException</code> if the provided <code>spell</code> is null.</li>
     *   <li>Add the spell to the internal repository (a <code>HashMap</code>), mapping its <code>SpellType</code> to a list of spells.</li>
     * </ul>
     *
     * @param spell the <code>Spell&lt;T&gt;</code> instance to register.
     */

    /**
     * <h2>Task 3.2: getAllSpells Method</h2>
     * <p>
     * Declare a method with the following header:
     * </p>
     * <pre>
     * List&lt;Spell&lt;T&gt;&gt; getAllSpells()
     * </pre>
     * <p>
     * The method should return a list containing all registered <code>Spell&lt;T&gt;</code> instances stored in the internal repository.
     * </p>
     *
     * @return a list of all <code>Spell&lt;T&gt;</code> instances.
     */