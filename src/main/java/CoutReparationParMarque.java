
public class CoutReparationParMarque {

    private String marque;
    private String nomMecanicien;
    private double coutReparation;

    public CoutReparationParMarque() {
    }

    public String getMarque() {
        return marque;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public String getNomMecanicien() {
        return nomMecanicien;
    }

    public void setNomMecanicien(String nomMecanicien) {
        this.nomMecanicien = nomMecanicien;
    }

    public double getCoutReparation() {
        return coutReparation;
    }

    public void setCoutReparation(double coutReparation) {
        this.coutReparation = coutReparation;
    }

    @Override
    public String toString() {
        return marque + " | " + nomMecanicien + " | " + coutReparation;
    }
}
