public class BuddyInfo {


    private String name;
    private String address;
    private String phonenum;

    public BuddyInfo(String name,String address, String phonenum){
        this.name = name;
        this.address = address;
        this.phonenum = phonenum;
    }

    public BuddyInfo(){
        this.name = "Mostafa";
        this.address = "6767 Ridgewood";
        this.phonenum = "613-675-9085";
    }
    public String getName(){

        return name;
    }



    public static void main(String[] args) {
        BuddyInfo buddy = new BuddyInfo("Vanessa","876 Ariana Grande Drive", "613-456-7890");
        String buddyName = buddy.getName();
        System.out.println("Hello "+buddyName);

    }
}
