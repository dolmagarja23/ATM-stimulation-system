import java.util.ArrayList;
public interface FileManager {
    void saveData(ArrayList<Account> accounts);
    ArrayList<Account> loadData();
}
