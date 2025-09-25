import java.util.ArrayList;

public class AddressBook {
    private ArrayList<BuddyInfo> buddyInfos;

    public AddressBook() {
        this.buddyInfos = new ArrayList<>();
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

    public ArrayList<BuddyInfo> getBuddyInfos() {
        return buddyInfos;
    }

    public static void main(String[] args) {
        BuddyInfo buddyInfo = new BuddyInfo("Sonai", "418 blahblah", "6136789816");
        AddressBook addressBook = new AddressBook();
        addressBook.addBuddyInfo(buddyInfo);
        addressBook.removeBuddy(0);
        System.out.println("Address Book");
    }
}