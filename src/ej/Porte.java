package ej;

public class Porte extends Bloc{
    private boolean verouille;

    public Porte(final int longeur, final int largeur, final int hauteur, final boolean verouille)  {
        super(longeur,largeur,hauteur);
        this.verouille = verouille;
        this.couleur = Couleur.BLEU;
    }

    public boolean estVerouille(){
        return verouille;
    }

    @Override
    public void afficherDescription() {

    }

    public void Verouille() throws PorteVerrouilleException{
        if (verouille){
            throw new PorteVerrouilleException();
        }else {
            verouille = false;
            System.out.println(verouille);
        }
    }
}
