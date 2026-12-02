package P1PT8.EX2;

//PROBLEMA2.
//una classe PermisConduir que tingui els atributs nom,
//tipusPermis i punts, i els corresponents mètodes set i get per a cada un d'ells.
//Afegeix un mètode anomenat imprimirPermis que imprimeixi per pantalla tots els
//atributs.
//Afegeix un mètode anomenat restarPunts que resti del total de punts del permís el
//número de punts que rebi com a paràmetre.



public class PermisConduir{

    private String nom;
    private String tipusPermis;
    private int punts;

    public PermisConduir(String nom, String tipusPermis, int punts) {
        this.nom = nom;
        this.tipusPermis = tipusPermis;
        this.punts = punts;
    }

    public String getTipusPermis() {
        return tipusPermis;
    }

    public int getPunts() {
        return punts;
    }

    public String getNom(){
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setPunts(int punts) {
        this.punts = punts;
    }

    public void setTipusPermis(String tipusPermis) {
        this.tipusPermis = tipusPermis;
    }

    public void restarPunts(int menysPunts) {
        setPunts(getPunts() - menysPunts);
    }

    @Override
    public String toString() {
        return "PermisConduir{" +
                "nom='" + nom + '\'' +
                ", tipusPermis='" + tipusPermis + '\'' +
                ", punts=" + punts +
                '}';
    }
}