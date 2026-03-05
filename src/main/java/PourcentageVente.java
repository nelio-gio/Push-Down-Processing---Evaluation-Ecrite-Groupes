public class PourcentageVente {

    private String marque;
    private double pourcentage;

    public PourcentageVente() {
    }

    public String getMarque() {
        return marque;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public double getPourcentage() {
        return pourcentage;
    }

    public void setPourcentage(double pourcentage) {
        this.pourcentage = pourcentage;
    }

    @Override
    public String toString() {
        return marque + " | " + pourcentage + "%";
    }
}