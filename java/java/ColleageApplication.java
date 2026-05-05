public class ColleageApplication {
    public static void main(String[] args) {
        
        Address addres1 = new Address();
        addres1.setLocation("HYD");
        addres1.setPincode(555555);
         
        Person p1 = new Person();
        p1.setName("Bingo");
        p1.setMoblieNumber(888888888);
        p1.setAddress(addres1);

        Address addr = p1.getAddress();
        System.out.println(addr.getLocation());
        System.out.println(addr.getPincode());

    }
}
