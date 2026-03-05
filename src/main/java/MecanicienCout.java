
public class MecanicienCout {

    private String mecanicien;
    private double coutReparationRapporte;

    public MecanicienCout() {
    }

    public String getMecanicien() {
        return mecanicien;
    }

    public void setMecanicien(String mecanicien) {
        this.mecanicien = mecanicien;
    }

    public double getCoutReparationRapporte() {
        return coutReparationRapporte;
    }

    public void setCoutReparationRapporte(double coutReparationRapporte) {
        this.coutReparationRapporte = coutReparationRapporte;
    }

    @Override
    public String toString() {
        return mecanicien + " | " + coutReparationRapporte;
    }
}