package modele;

import java.util.Objects;
public class Client implements Comparable<Client> {
    private static int compteurId = 0;
    private int id;
    private String cin;
    private String nom;
    private String prenom;
    private String telephone;
    private int totalNuitees;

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
    public int getTotalNuitees(){
        return this.totalNuitees ;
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
        this.totalNuitees  = 0;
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
        this.totalNuitees  = autre.totalNuitees ;
    }
    @Override public String toString(){
        return "Client #" + id + " [" + cin + " - " + nom + " " + prenom + ", tel=" + telephone+ ", nuitees=" + totalNuitees  + "]";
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

    void ajouterNuitees(int n) {
        if (this.totalNuitees + n < 0) {
            this.totalNuitees = 0;
        } else {
            this.totalNuitees += n;
        }
    }
    @Override
    public int compareTo(Client autre) {
        if (autre == null) {
            throw new IllegalArgumentException("Impossible de comparer avec un client null.");
        }
        int cmpNom = this.nom.compareToIgnoreCase(autre.nom);
        if (cmpNom != 0) {
            return cmpNom;
        }
        int cmpPrenom = this.prenom.compareToIgnoreCase(autre.prenom);
        if (cmpPrenom != 0) {
            return cmpPrenom;
        }
        return this.cin.compareToIgnoreCase(autre.cin);
    }
}
