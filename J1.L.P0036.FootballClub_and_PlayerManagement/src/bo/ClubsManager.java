package bo;
/**
 *
 * @author Minh
 */
import models.Club;
import fileio.ClubsFile;
import validator.ClubsValid;
import java.util.ArrayList;
import java.util.List;

public class ClubsManager implements IManager<Club> {

    private List<Club> list;
    private ClubsFile fileManager;
    private boolean saved;

    public ClubsManager() {
        list = new ArrayList<>();
        fileManager = new ClubsFile();
        saved = true;
    }

    @Override
    public List<Club> getAll() {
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
    public Club searchById(String id) {
        for (Club c : list) {
            if (c.getClubID().equalsIgnoreCase(id)) {
                return c;
            }
        }
        return null;
    }

    @Override
    public boolean add(Club club) throws Exception {
        // Gọi thẳng hàm checkDuplicateID từ package validator của bạn
        ClubsValid validator = new ClubsValid();
        validator.checkDuplicateID(club.getClubID(), list);
        
        list.add(club);
        saved = false;
        return true;
    }

    public List<Club> filterByBudget(double maxBudget) {
        List<Club> result = new ArrayList<>();
        for (Club c : list) {
            if (c.getBudget() <= maxBudget) {
                result.add(c);
            }
        }
        return result;
    }
}