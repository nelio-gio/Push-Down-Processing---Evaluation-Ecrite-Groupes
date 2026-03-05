public class VenteParModele {

    private int nbrePiecesGetz;
    private int nbrePiecesPride;
    private int nbrePiecesLacetti;

    public VenteParModele() {
    }

    public int getNbrePiecesGetz() {
        return nbrePiecesGetz;
    }

    public void setNbrePiecesGetz(int nbrePiecesGetz) {
        this.nbrePiecesGetz = nbrePiecesGetz;
    }

    public int getNbrePiecesPride() {
        return nbrePiecesPride;
    }

    public void setNbrePiecesPride(int nbrePiecesPride) {
        this.nbrePiecesPride = nbrePiecesPride;
    }

    public int getNbrePiecesLacetti() {
        return nbrePiecesLacetti;
    }

    public void setNbrePiecesLacetti(int nbrePiecesLacetti) {
        this.nbrePiecesLacetti = nbrePiecesLacetti;
    }

    @Override
    public String toString() {
        return "GETZ: " + nbrePiecesGetz + " | PRIDE: " + nbrePiecesPride + " | LACETTI: " + nbrePiecesLacetti;
    }
}