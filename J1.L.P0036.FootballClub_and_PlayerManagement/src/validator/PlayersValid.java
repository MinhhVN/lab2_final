package validator;
/**
 *
 * @author Minh
 */
import java.util.List;
import models.Player;

public class PlayersValid {

    public static void checkDuplicateID(String id, List<Player> list) throws Exception {
        for (Player p : list) {
            if (p.getPlayerID().equalsIgnoreCase(id)) {
                throw new Exception("This player ID already exists!");
            }
        }
    }
}