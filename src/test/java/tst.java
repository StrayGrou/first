import org.example.Main;
import org.junit.Test;
import static org.junit.Assert.*;

public class tst {

    @Test
    public void testCheckAgeWithChild() {

        String result = Main.checkAge(5);
        assertEquals("5 - ребенок", result);

        result = Main.checkAge(17);
        assertEquals("17 - ребенок", result);
    }

    @Test
    public void Adult() {

        String result = Main.checkAge(18);
        assertEquals("18 - взрослый", result);

        result = Main.checkAge(30);
        assertEquals("30 - взрослый", result);

        result = Main.checkAge(64);
        assertEquals("64 - взрослый", result);
    }

    @Test
    public void Pensioner() {

        String result = Main.checkAge(65);
        assertEquals("65 - пенсионер", result);

        result = Main.checkAge(80);
        assertEquals("80 - пенсионер", result);

        result = Main.checkAge(100);
        assertEquals("100 - пенсионер", result);
    }

    @Test
    public void InvalidAge() {

        String result = Main.checkAge(-1);
        assertEquals("Некорректный возраст", result);

        result = Main.checkAge(-100);
        assertEquals("Некорректный возраст", result);
    }

    @Test
    public void Values() {

        assertEquals("0 - ребенок", Main.checkAge(0));
        assertEquals("17 - ребенок", Main.checkAge(17));
        assertEquals("18 - взрослый", Main.checkAge(18));
        assertEquals("64 - взрослый", Main.checkAge(64));
        assertEquals("65 - пенсионер", Main.checkAge(65));
    }
}