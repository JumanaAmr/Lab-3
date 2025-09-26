import java.util.ArrayList;

public class AddressBook {
    private ArrayList<BuddyInfo> buddies;

    public AddressBook() {
        buddies = new ArrayList<>();
    }

    public void addBuddy(BuddyInfo buddy) {
        if (buddy != null) {
            buddies.add(buddy);
        }
    }

    public void removeBuddy(BuddyInfo buddy) {
        buddies.remove(buddy);
    }

    // New method for testing in a branch
    public BuddyInfo getFirstBuddy() {
        if (buddies.isEmpty()) {
            return null;
        }
        return buddies.get(0);
    }

    public static void main(String[] args) {
        System.out.println("Address Book");

        AddressBook addressBook = new AddressBook();
        BuddyInfo buddy1 = new BuddyInfo("Alice", "somewhere","123-4567");

        addressBook.addBuddy(buddy1);

        addressBook.removeBuddy(buddy1);
    }
}
