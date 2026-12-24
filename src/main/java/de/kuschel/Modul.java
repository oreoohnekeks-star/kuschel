package de.kuschel;

public enum Modul {
    SCHNULLER("Schnuller-Anzeige"),
    TEDDY("Teddy-Begleiter"),
    FLASCHE("Fläschchen-Timer"),
    RASSEL("Sprung-Rassel"),
    HERZEN("Herzchen-Spur"),
    SCHLAF("Müdigkeits-Balken"),
    KLOETZE("Bauklotz-Koordinaten"),
    SCHLAFLIED("Schlaflied");

    public final String titel;
    public boolean an;

    Modul(String titel) { this.titel = titel; }
}
