import java.util.Objects;
public class Client {
    private static int compteurId = 0;
    private int id;
    private String cin;
    private String nom;
    private String prenom;
    private String telephone;
    private int nbNuitees;

    //Getters
    public int getId() {
        return this.id;
    }
    public String getCin(){
        return this.cin;
    }
    public String getNom(){
        return this.nom;
    }
    public String getPrenom(){
        return this.prenom;
    }
    public String getTelephone(){
        return this.telephone;
    }
    public int getnbNuitees(){
        return this.nbNuitees;
    }

    // Setters
    public void setNom(String nom){
        if(nom == null || nom.trim().isEmpty()){
            throw new IllegalArgumentException("Le nom ne peut pas etre vide.");
        }
        this.nom = nom.trim();
    }
    public void setPrenom(String prenom){
        if(prenom == null || prenom.trim().isEmpty()){
            throw new IllegalArgumentException("Le prenom ne peut pas etre vide.");
        }
        this.prenom = prenom.trim();
    }
    public void setCin(String cin){
        if(cin == null || cin.trim().isEmpty()) {
            throw new IllegalArgumentException("CIN ne peut pas etre vide.");
        }
        this.cin = cin.trim().toUpperCase();
    }

    public void setTelephone(String telephone){
        if(telephone == null || telephone.trim().isEmpty()) {
            throw new IllegalArgumentException("telephone ne peut pas etre vide.");
        }
        this.telephone = telephone.trim();
    }

    // Constructors
    public Client(String cin, String nom, String prenom, String telephone){
        setNom(nom);
        setPrenom(prenom);
        setCin(cin);
        setTelephone(telephone);
        this.id = ++compteurId;
        this.nbNuitees = 0;
    }
    public Client(String cin, String nom, String prenom){
        this(cin, nom, prenom, "Non renseigne");
    }
    public Client(Client autre){
        if (autre == null) throw new IllegalArgumentException("Le client a copier ne peut pas etre null.");
        this.id = autre.id;
        this.cin = autre.cin;
        this.nom = autre.nom;
        this.prenom = autre.prenom;
        this.telephone = autre.telephone;
        this.nbNuitees = autre.nbNuitees;
    }
    @Override public String toString(){
        return "Client #" + id + " [" + cin + " - " + nom + " " + prenom + ", tel=" + telephone+ ", nuitees=" + nbNuitees + "]";
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Client)) return false;

        Client autre = (Client) obj;
        return Objects.equals(this.cin, autre.cin);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cin);
    }

}
