package org.example;

public class NiveauDeMer {
    enum Niveau {Faible , Moyen, Eleve}

    private int nivFaible;
    private int nivMoyen;
    private int nivEleve;
    public NiveauDeMer() {

    }
    int getNiveauFaible (){
        return nivFaible;
    }
    int getNiveauMoyen(){
        return nivMoyen;
    }
    int getNiveauEleve (){
        return nivEleve;
    }
    void setNiveau(int faible , int moyen, int eleve){
        if (faible < 0 || faible > moyen || moyen > eleve ){
            throw new IllegalArgumentException("Les arguments ne sont pas valides !");
        }
        nivFaible = faible;
        nivMoyen = moyen;
        nivEleve = eleve;
    }
    Niveau getNiveau(int valeur) {
        if (valeur >= nivFaible && valeur < nivMoyen) {
            return Niveau.Faible;
        }
        if (valeur >= nivMoyen && valeur < nivEleve) {
            return Niveau.Moyen;
        }
        if (valeur >= nivEleve) {
            return Niveau.Eleve;
        }
        throw new HorsNiveauException("Valeur hors niveau : " + valeur);
    }
}
