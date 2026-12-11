public class Main {
    public static void main(String[] args) {
        Client client1 = new Client("as14925", "Kada", "Abdelhamid", "0716100203");
        Client client2 = new Client("as14928", "Kada", "Abdelhay", "0716100405");
        System.out.println(client1);
        System.out.println(client2);

        Client client11 = new Client("as14305", "Kada", "Abdelhamid");
        Client client12 = new Client("as14928", "Kada", "Abdelhay");
        System.out.println(client11);
        System.out.println(client12);

        Client copie = new Client(client1);
        try {
            new Client("", "Kada", "Abdel");
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}