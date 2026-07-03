package bo;

import models.Player;
import fileio.PlayersFile;
import validator.PlayersValid;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class PlayersManager implements IManager<Player> {

    private List<Player> list;
    private PlayersFile fileManager;
    private ClubsManager clubManager;
    private boolean saved;

    public PlayersManager(ClubsManager clubManager) {
        this.clubManager = clubManager;
        this.list = new ArrayList<>();
        fileManager = new PlayersFile();
        saved = true;
    }

    @Override
    public List<Player> getAll() {
        return list;
    }

    @Override
    public boolean isSaved() {
        return saved;
    }

    @Override
    public void setSaved(boolean status) {
        this.saved = status;
    }

    @Override
    public void readFromFile() throws Exception {
        list.clear();
        list.addAll(fileManager.loadData());
        saved = true;
    }

    @Override
    public void saveToFile() throws Exception {
        fileManager.saveData(list);
        saved = true;
    }

    @Override
    public Player searchById(String id) {
        for (Player p : list) {
            if (p.getPlayerID().equalsIgnoreCase(id)) {
                return p;
            }
        }
        return null;
    }

    public boolean isShirtNumberDuplicate(String clubID, int shirtNumber, String currentPlayerID) {
        for (Player p : list) {
            if (p.getClubID().equalsIgnoreCase(clubID) && p.getShirtNumber() == shirtNumber) {
                if (currentPlayerID != null && p.getPlayerID().equalsIgnoreCase(currentPlayerID)) {
                    continue;
                }
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean add(Player player) throws Exception {
        PlayersValid.checkDuplicateID(player.getPlayerID(), list);
        
        if (clubManager.searchById(player.getClubID()) == null) {
            throw new Exception("This club does not exist!");
        }  
        if (isShirtNumberDuplicate(player.getClubID(), player.getShirtNumber(), null)) {
            throw new Exception("This shirt number already exists in this club!");
        }       
        list.add(player);
        saved = false;
        return true;
    }

    public boolean remove(String id) throws Exception {
        Player p = searchById(id);
        if (p == null) {
            throw new Exception("This player does not exist!");
        }
        list.remove(p);
        saved = false;
        return true;
    }

    public List<Player> searchByName(String partialName) {
        List<Player> result = new ArrayList<>();
        for (Player p : list) {
            if (p.getPlayerName().toLowerCase().contains(partialName.toLowerCase())) {
                result.add(p);
            }
        }
        return result;
    }

    public List<Player> searchByPosition(String targetPosition) {
        List<Player> result = new ArrayList<>();
        for (Player p : list) {
            if (p.getPosition().equalsIgnoreCase(targetPosition)) {
                result.add(p);
            }
        }
        return result;
    }

    public void sortByClubNameAndShirt() {
        Collections.sort(list, new Comparator<Player>() {
            @Override
            public int compare(Player p1, Player p2) {
                String cName1 = clubManager.searchById(p1.getClubID()).getClubName();
                String cName2 = clubManager.searchById(p2.getClubID()).getClubName();
                int nameCompare = cName1.compareToIgnoreCase(cName2);
                if (nameCompare != 0) {
                    return nameCompare;
                }
                return Integer.compare(p1.getShirtNumber(), p2.getShirtNumber());
            }
        });
    }
}