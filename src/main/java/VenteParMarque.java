public class VenteParMarque {

    private String marque;
    private int nbrePieces;

    public VenteParMarque() {
    }

    public String getMarque() {
        return marque;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public int getNbrePieces() {
        return nbrePieces;
    }

    public void setNbrePieces(int nbrePieces) {
        this.nbrePieces = nbrePieces;
    }

    @Override
    public String toString() {
        return marque + " | " + nbrePieces;
    }
}
