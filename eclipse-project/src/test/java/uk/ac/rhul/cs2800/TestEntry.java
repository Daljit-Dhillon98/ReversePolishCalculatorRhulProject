package uk.ac.rhul.cs2800;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class TestEntry {

  private Entry en;
  private Stack st;

  @Test
  /*
   * Test 1 Faked the getString method to return the correct String output. 
   * Test 10 Updated test to throw BadType.
   */
  void testStringEntryBruteForce() throws BadType {
    en = new Entry("hello");
    assertEquals("hello", en.getString(), "Tests that the entry is made with the message 'hello'");
  }

  @Test
  /*
   * Test 2 The getString method now retrieves the stringEntry variable associated with the specific
   * Entry. 
   * Test 11 Updated test to throw BadType.
   */
  void testStringEntryThoroughly() throws BadType {
    en = new Entry("hello");
    assertEquals("hello", en.getString(), "Tests that the entry is made with the message 'hello'");
    en = new Entry("Daljit's assignment");
    assertEquals("Daljit's assignment", en.getString(),
        "Tests that the entry's message correctly adapts to what it is made with");
  }

  @Test
  /*
   * Test 3 Faked the getValue method to return the correct float output. 
   * Test 12 Updated test to throw BadType.
   */
  void testFloatEntryBruteForce() throws BadType {
    en = new Entry((float) 10.2);
    assertEquals(10.2f, en.getValue(), "Tests that the entry is made with the value of 10.2");
  }

  @Test
  /*
   * Test 4 The getValue method now retrieves the floatEntry variable associated with the specific
   * Entry. 
   * Test 13 Updated test to throw BadType.
   */
  void testFloatEntryThoroughly() throws BadType {
    en = new Entry((float) 10.2);
    assertEquals(10.2f, en.getValue(), "Tests that the entry is made with the value of 10.2");
    en = new Entry((float) 10.8);
    assertEquals(10.8f, en.getValue(),
        "Tests that the entry float correctly adapts to what it is made with");
  }

  @Test
  /*
   * Test 5 Fakes the getSymbol method to return the correct symbol output. 
   * Test 14 Updated test to throw BadType.
   */
  void testSymbolEntryBruteForce() throws BadType {
    en = new Entry(Symbol.LEFT_BRACKET);
    assertEquals(Symbol.LEFT_BRACKET, en.getSymbol(),
        "Tests that the entry is made with a symbol object whose value is LEFT_BRACKET");
  }

  @Test
  /*
   * Test 6 The getSymbol method now retrieves the symbol variable associated with the specific
   * Entry. 
   * Test 15 Updated test to throw BadType.
   */
  void testSymbolEntryThoroughly() throws BadType {
    en = new Entry(Symbol.LEFT_BRACKET);
    assertEquals(Symbol.LEFT_BRACKET, en.getSymbol(),
        "Tests that the entry is made with a symbol object whose value is LEFT_BRACKET");
    en = new Entry(Symbol.RIGHT_BRACKET);
    assertEquals(Symbol.RIGHT_BRACKET, en.getSymbol(),
        "Tests that the entry symbol correctly adapts to what it is made with");
  }

  @Test
  /*
   * Test 7 Faked the getType method to return the correct type output. 
   * Test 16 Updated test to throw BadType.
   */
  void testTypeEntryBruteForce() throws BadType {
    en = new Entry("Hello");
    assertEquals(Type.STRING, en.getType(),
        "Tests that the entry is made with a symbol object whose value is LEFT_BRACKET");
  }

  @Test
  /*
   * Test 8 The getType method now retrieves the type variable associated with the specific Entry.
   * Test 17 Updated test to throw BadType.
   */
  void testTypeEntryThoroughly() throws BadType {
    en = new Entry("Hello");
    assertEquals(Type.STRING, en.getType(),
        "Tests that the entry is made with a type object whose value is LEFT_BRACKET");
    en = new Entry(999);
    assertEquals(Type.NUMBER, en.getType(),
        "Tests that the entry type correctly adapts to what it is made with");
  }

  @Test
  /*
   * Test 9 The getString method now throws an exception when called on an Entry who's type is not
   * type.STRING. Created a custom exception BadType to deal with invalid getters.
   */
  void testGetStringInvalid() {
    Exception e = assertThrows(BadType.class, () -> {
      en = new Entry(Symbol.LEFT_BRACKET);
      en.getString();
    });
    assertEquals(e.getMessage(), Entry.notValidMsg + "String");
  }

  @Test
  /*
   * Test 18 The getValue method now throws an exception when called on an Entry who's type is not
   * type.NUMBER.
   */
  void testGetFloatInvalid() throws BadType {
    Exception e = assertThrows(BadType.class, () -> {
      en = new Entry("Hello");
      en.getValue();
    });
    assertEquals(e.getMessage(), Entry.notValidMsg + "Float");
  }

  @Test
  /*
   * Test 19 The getSymbol method now throws an exception when called on an Entry who's type is not
   * type.SYMBOL.
   */
  void testGetSymbolInvalid() throws BadType {
    Exception e = assertThrows(BadType.class, () -> {
      en = new Entry("Hello");
      en.getSymbol();
    });
    assertEquals(e.getMessage(), Entry.notValidMsg + "symbol");
  }

  @Test
  /*
   * Test 20 Faked the equals method by overriding it and forcing it to return true.
   */
  void testEntryEqualsBruteForce() {
    en = new Entry("Hello");
    assertEquals(en.equals(new Entry("Hello")), true,
        "en shouldd be considered 'equal' to an identically created Entry");
  }

  @Test
  /*
   * Test 21 The equals method now returns false by default and will only return true if the given
   * comparison object is not unassigned.
   */
  void testEntryEqualsNull() {
    en = new Entry("Hello");
    assertEquals(en.equals(null), false,
        "The equals method should return false instead of an error");
  }

  @SuppressWarnings("unlikely-arg-type")
  @Test
  /*
   * Test 22 The initial branch now also checks if the given comparison object is not an instance of
   * Entity and returns false if either condition is not met.
   */
  void testEntryEqualsIncompatible() {
    st = new Stack();
    en = new Entry("Hello");
    assertEquals(en.equals(st), false, "The equals method should return false instead of an error");
  }

  @Test
  /*
   * Test 23 Added a check following the previous branch to see if the two entries types are the
   * same; returns false if not.
   */
  void testEntryEqualsTypes() {
    en = new Entry("Hello");
    assertEquals(en.equals(new Entry(70)), false,
        "The equals method should return false as the types are different");
  }

  @Test
  /*
   * Test 24 After fulfilling the branch, the equals method now compares the values of the two
   * string entries via their stringEntry values.
   */
  void testEntryEqualsStringType() {
    en = new Entry("Hello");
    assertEquals(en.equals(new Entry("Hello")), true,
        "en should be considered equal to an identically created Entry");
    assertEquals(en.equals(new Entry("No")), false,
        "Tests that equals correctly adapts to what it is called to; should be false in this case");
  }

  @Test
  /*
   * Test 25 Before comparing values, the equals method now checks if the comparison objects type 
   * is String, and if not, then a number. The entries values are checked by comparing their 
   * specific entry variables e.g. their floatEntry variables in the case of numbers.
   */
  void testEntryEqualsFloatType() {
    en = new Entry((float) 71.2);
    assertEquals(en.equals(new Entry((float) 71.2)), true,
        "en should be considered equal to an identically created Entry");
    assertEquals(en.equals(new Entry(71)), false,
        "Tests that equals correctly adapts to what it is called to; should be false in this case");
  }

  @Test
  /*
   * Test 26 The equals method now also checks for the comparison Entry's type to be a symbol. If it
   * is, the symbol value of both entries are compared.
   */
  void testEntryEqualsSymbolType() {
    en = new Entry(Symbol.LEFT_BRACKET);
    assertEquals(en.equals(new Entry(Symbol.LEFT_BRACKET)), true,
        "en should be considered equal to an identically created Entry");
    assertEquals(en.equals(new Entry(Symbol.RIGHT_BRACKET)), false,
        "Tests that equals correctly adapts to what it is called to; should be false in this case");
  }

  @Test
  /*
   * Test 27 The equals method now also checks if the comparison Entry's type is invalid. If it is,
   * the equals method returns true.
   */
  void testEntryEqualsInvalidType() {
    en = new Entry(Symbol.INVALID);
    assertEquals(en.equals(new Entry(Symbol.INVALID)), true,
        "en should be considered equal to an identically created Entry");
  }

  @Test
  /*
   * Test 28 Used the default Objects method hash to compare the hashCode values of two entities.
   */
  void testHashcode() {
    en = new Entry("Hello");
    assertEquals(en.hashCode(), new Entry("Hello").hashCode(),
        "en should have the same hashcode as an identically created Entry");
  }

  @Test
  /*
   * Test 29 The Symbol class now has a toString method to return it's value as a readable String.
   */
  void testSymboltoString() throws BadType {
    en = new Entry(Symbol.LEFT_BRACKET);
    assertEquals(en.getSymbol().toString(), "(");
  }

  @Test
  /*
   * Test 30 The Type class now has a toString method to return it's value as a readable String.
   */
  void testTypetoString() throws BadType {
    en = new Entry(Symbol.LEFT_BRACKET);
    assertEquals(en.getType().toString(), "Symbol");
  }

  @Test
  /*
   * Test 31 The Entry constructor in regards to Symbol now has a branch to make the type either
   * invalid or symbol depending on the value of the symbol.
   */
  void testTypeInvalid() throws BadType {
    en = new Entry(Symbol.INVALID);
    assertEquals(en.getType(), Type.INVALID,
        "An Entry made with an invalid symbol should have an invalid type");
  }

}
