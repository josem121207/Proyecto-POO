package Administrador;

/**
 * Fecha simple (dia, mes, anio). La usan los reportes con rango de fechas (RF08).
 * Las reservas guardan su fecha como texto "dd/mm/aaaa"; desdeTexto la convierte.
 */
public class Fecha {
    private int dia;
    private int mes;
    private int anio;
    private static int[] diasMes = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

    public Fecha(int dia, int mes, int anio) {
        this.dia = dia;
        this.mes = mes;
        this.anio = anio;
    }

    // Convierte "27/11/2026" en Fecha; devuelve null si el texto no es valido
    public static Fecha desdeTexto(String texto) {
        try {
            String[] partes = texto.trim().split("/");
            Fecha f = new Fecha(Integer.parseInt(partes[0]), Integer.parseInt(partes[1]), Integer.parseInt(partes[2]));
            return f.esValida() ? f : null;
        } catch (RuntimeException ex) {
            return null;
        }
    }

    public int getDia() {
        return dia;
    }

    public int getMes() {
        return mes;
    }

    public int getAnio() {
        return anio;
    }

    public boolean esBisiesto(int a) {
        return (a % 4 == 0 && a % 100 != 0) || a % 400 == 0;
    }

    public int diasDelMes(int m, int a) {
        if (m == 2 && esBisiesto(a)) {
            return 29;
        }
        return diasMes[m - 1];
    }

    public boolean esValida() {
        if (anio < 2000 || mes < 1 || mes > 12) {
            return false;
        }
        return dia >= 1 && dia <= diasDelMes(mes, anio);
    }

    // Numero aaaammdd para comparar: 27/11/2026 -> 20261127
    public int valor() {
        return anio * 10000 + mes * 100 + dia;
    }

    // true si esta fecha esta entre desde y hasta (ambas incluidas)
    public boolean estaEntre(Fecha desde, Fecha hasta) {
        return valor() >= desde.valor() && valor() <= hasta.valor();
    }

    // Dias transcurridos desde el 01/01/2000 (sirve para restar fechas)
    public int diasDesde2000() {
        int total = 0;
        for (int a = 2000; a < anio; a++) {
            total += esBisiesto(a) ? 366 : 365;
        }
        for (int m = 1; m < mes; m++) {
            total += diasDelMes(m, anio);
        }
        return total + dia;
    }

    // Dias del rango desde..hasta, contando ambos extremos
    public static int diasEntre(Fecha desde, Fecha hasta) {
        return hasta.diasDesde2000() - desde.diasDesde2000() + 1;
    }

    @Override
    public String toString() {
        String d = (dia < 10 ? "0" : "") + dia;
        String m = (mes < 10 ? "0" : "") + mes;
        return d + "/" + m + "/" + anio;
    }
}