import java.util.ArrayList;

public class AddressBook {
    private ArrayList<BuddyInfo> buddyInfos;

    public AddressBook() {
        buddyInfos = new ArrayList<>();
    }

    public void addBuddyInfo(BuddyInfo buddy) {
        if (buddy != null) {
            buddyInfos.add(buddy);
        }
    }

    public BuddyInfo removeBuddy(int index) {
        if (index >= 0 && index < buddyInfos.size()) {
            return buddyInfos.remove(index);
        }
        return null;
    }

    public static void main(String[] args) {
        System.out.println("Address Book");

    }
}