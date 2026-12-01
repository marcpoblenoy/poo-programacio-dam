package P1PT8.EX1;

//    Crea una classe Cotxe que tingui els atributs model i matrícula, i els
//    corresponents mètodes set i get per a cada un.
//    Crea una altra classe CotxeTest amb un main on es creïn 2 objectes de tipus Cotxe i
//    es provin els seus mètodes set i get.

public class Cotxe {

    private String model;
    private String matricula;

    public Cotxe(String model, String matricula){
        this.model = model;
        this.matricula = matricula;
    }

    public String getModel() {
        return model;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public void informacio() {
        System.out.println("el coche es un " + getModel() + " y te la matricula " + getMatricula());
    }


}
