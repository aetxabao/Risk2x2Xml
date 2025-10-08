package edu.masanz.da.lmgi;

public class Jugadas {

    private int contador;
    private Ataque ataque1;
    private Ataque ataque2;
    private Ataque ataque3;
    private Ataque ataque4;
    private Ataque ataque5;
    private Ataque ataque6;
    private Ataque ataque7;
    private Ataque ataque8;
    private Ataque ataque9;
    private Ataque ataque10;


    /**
     * Método que añade un ataque a la lista de ataques.
     * Dependiendo del valor del contador, se añade a una variable u otra.
     * El contador se incrementa en 1 cada vez que se añade un ataque.
     * Sólo puede haber hasta 10 ataques.
     * @param ataque Ataque a añadir
     */
    public void addAtaque(Ataque ataque) {
        contador++;
        switch (contador) {
            case 1:
                ataque1 = ataque;
                break;
            case 2:
                ataque2 = ataque;
                break;
            case 3:
                ataque3 = ataque;
                break;
            case 4:
                ataque4 = ataque;
                break;
            case 5:
                ataque5 = ataque;
                break;
            case 6:
                ataque6 = ataque;
                break;
            case 7:
                ataque7 = ataque;
                break;
            case 8:
                ataque8 = ataque;
                break;
            case 9:
                ataque9 = ataque;
                break;
            case 10:
                ataque10 = ataque;
                break;
        }
    }

    /**
     * Devuelve el número de ataques realizados
     * @return Número de ataques realizados
     */
    public int cuantosAtaques() {
        return contador;
    }

    /**
     * Devuelve la representación en XML de las jugadas
     * @return String con el XML de las jugadas
     */
    public String toXml() {
        String s = "<jugadas>\n";
        if (ataque1 != null) s += ataque1.toXml();
        if (ataque2 != null) s += ataque2.toXml();
        if (ataque3 != null) s += ataque3.toXml();
        if (ataque4 != null) s += ataque4.toXml();
        if (ataque5 != null) s += ataque5.toXml();
        if (ataque6 != null) s += ataque6.toXml();
        if (ataque7 != null) s += ataque7.toXml();
        if (ataque8 != null) s += ataque8.toXml();
        if (ataque9 != null) s += ataque9.toXml();
        if (ataque10 != null) s += ataque10.toXml();
        s += "</jugadas>\n";
        return s;
    }

    public static void main(String[] args) {
        Territorio t1 = new Territorio("Buztintxuri", 1, 4);
        Territorio t2 = new Territorio("Arrosadia", 2, 3);
        Jugadas jugadas = new Jugadas();
        Ataque a1 = new Ataque(t1, t2);
        Tirada tirada = a1.ataca();
        jugadas.addAtaque(a1);

        System.out.println(jugadas.toXml());

        System.out.println(tirada);
    }
}
