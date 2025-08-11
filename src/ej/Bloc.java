package ej;

public abstract class Bloc implements IBloc {
    protected int longeur;
    protected int largeur;
    protected int hauteur;
    protected Couleur couleur;


    public Bloc(final int longeur, final int largeur, final int hauteur){
        this.longeur = longeur;
        this.largeur = largeur;
        this.hauteur = hauteur;

    }

    public int getLongeur() {
        return longeur;
    }

    public int getLargeur() {
        return largeur;
    }

    public int getHauteur() {
        return hauteur;
    }

    public void setCouleur(Couleur couleur) {
        this.couleur = couleur;
    }
}
