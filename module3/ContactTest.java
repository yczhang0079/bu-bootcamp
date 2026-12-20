package module3;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ContactTest {

    private static final String NAME = "Ada Lovelace";
    private static final String PHONE = "+1 617 555 0101";

    private Contact contact;

    @BeforeEach
    void setUp() {
        contact = new Contact(NAME, PHONE);
    }

    @Test
    void constructor_setsNameCorrectly() {
        assertEquals(NAME, contact.getName());
    }

    @Test
    void constructor_setsPhoneCorrectly() {
        assertEquals(PHONE, contact.getPhone());
    }

    @Test
    void getName_returnsExactString_notTransformed() {
        assertEquals(NAME, contact.getName());
    }

    @Test
    void toString_containsName() {
        assertTrue(contact.toString().contains(NAME));
    }

    @Test
    void toString_containsPhone() {
        assertTrue(contact.toString().contains(PHONE));
    }

    @Test
    void twoContacts_withSameName_areIndependentObjects() {
        Contact other = new Contact(NAME, "+1 617 555 9999");

        assertNotSame(contact, other);
        assertEquals(contact.getName(), other.getName());
        assertEquals(PHONE, contact.getPhone());
        assertEquals("+1 617 555 9999", other.getPhone());
    }

    @Test
    void toString_returnsNameAndPhoneInExactFormat() {
        assertEquals("Ada Lovelace | +1 617 555 0101", contact.toString());
    }
}