import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.Test;

public class Tests {
    @Test
    public void testGetName(){
        Doc temp = new Doc("randomName", "randomLocation");
        assertEquals("randomName", temp.getName());
    }

    @Test
    public void testGetName1(){
        Doc temp = new Doc("randomName", "randomLocation");
        temp.setName("");
        temp.setName("     ");
        assertEquals("randomName", temp.getName());
    }

    @Test
    public void testChangeName(){
        Doc temp = new Doc("randomName", "randomLocation");
        temp.setName("newName");
        temp.setName("");
        temp.setName("     ");
        assertEquals("newName", temp.getName());
    }
}
