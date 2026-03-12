package es1;

enum Dipartimento {
    PRODUZIONE, AMMINISTRAZIONE, VENDITE
}

abstract class Dipendente {

    private String matricola;
    private double base;
    private Dipartimento reparto;

    public Dipendente(String mat, double base, Dipartimento rep) {
        matricola = mat;
        this.base = base;
        reparto = rep;
    }

    public String getMatricola() {
        return matricola;
    }

    public double getBase() {
        return base;
    }

    public Dipartimento getReparto() {
        return reparto;
    }

    public abstract double calcolaStipendio();
}

class DipendenteFullTime extends Dipendente {

    public DipendenteFullTime(String mat, double stipMensile, Dipartimento rep) {
        super(mat, stipMensile, rep);
    }

    public double calcolaStipendio() {
        return getBase();
    }
}

class DipendentePartTime extends Dipendente {

    private int oreSettimana;

    public DipendentePartTime(String mat, double euroOra, int oreSett, Dipartimento rep) {
        super(mat, euroOra, rep);
        oreSettimana = oreSett;
    }

    public double calcolaStipendio() {
        return getBase() * oreSettimana * 4;
    }
}

class Dirigente extends Dipendente {

    private double bonusAnno;

    public Dirigente(String mat, double stipBase, double bonus, Dipartimento rep) {
        super(mat, stipBase, rep);
        bonusAnno = bonus;
    }

    public double calcolaStipendio() {
        return getBase() + (bonusAnno / 12);
    }
}

class Main {

    public static void main(String[] args) {

        Dipendente[] lista = new Dipendente[4];

        lista[0] = new DipendenteFullTime("FT01", 1950, Dipartimento.PRODUZIONE);
        lista[1] = new DipendenteFullTime("FT02", 2400, Dipartimento.AMMINISTRAZIONE);
        lista[2] = new DipendentePartTime("PT10", 14.5, 20, Dipartimento.VENDITE);
        lista[3] = new Dirigente("DIR01", 4200, 9600, Dipartimento.AMMINISTRAZIONE);

        double totale = 0;

        System.out.println("Stipendi dei dipendenti:");
        System.out.println("------------------------");

        for (int i = 0; i < lista.length; i++) {
            Dipendente d = lista[i];
            double stipendio = d.calcolaStipendio();
            totale = totale + stipendio;

            System.out.println("Matricola: " + d.getMatricola() +
                    "   Reparto: " + d.getReparto() +
                    "   Stipendio: " + stipendio + " euro");
        }

        System.out.println("------------------------");
        System.out.println("Totale da pagare questo mese: " + totale + " euro");
    }
}