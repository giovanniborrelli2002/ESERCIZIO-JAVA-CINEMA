package eser10dic_cellulare;
import java.util.Scanner;

public class Cinema {

private final int capienza;

private int[] sinistra;
private int[] centrale;
private int[] destra;

private int contSinistra = 0;
private int contCentrale = 0;
private int contDestra = 0;

private int prossimoBiglietto = 1;
private int prossimaZona = 0;

public Cinema(int capienza) {

if (capienza < 1 || capienza > 10000) {
throw new IllegalArgumentException("Capienza non valida!");
}

this.capienza = capienza;

sinistra = new int[(capienza + 2) / 3];
centrale = new int[(capienza + 1) / 3];
destra = new int[capienza / 3];
}

public int postiLiberi() {
return capienza - (contSinistra + contCentrale + contDestra);
}

public boolean vendiBiglietti(int quantita) {

if (quantita <= 0) {
System.out.println("Quantita non valida!");
return false;
}

if (quantita > postiLiberi()) {
System.out.println("Posti insufficienti!");
System.out.println("Posti disponibili: " + postiLiberi());
return false;
}

for (int i = 0; i < quantita; i++) {

while (true) {

if (prossimaZona == 0 && contCentrale < centrale.length) {
centrale[contCentrale++] = prossimoBiglietto++;
prossimaZona = 1;
break;
}

if (prossimaZona == 1 && contSinistra < sinistra.length) {
sinistra[contSinistra++] = prossimoBiglietto++;
prossimaZona = 2;
break;
}

if (prossimaZona == 2 && contDestra < destra.length) {
destra[contDestra++] = prossimoBiglietto++;
prossimaZona = 0;
break;
}

prossimaZona = (prossimaZona + 1) % 3;
}
}

System.out.println("Venduti " + quantita + " biglietti!");
return true;
}

public void stampaRiepilogo() {

System.out.println("\n------ RIEPILOGO CINEMA ------");

System.out.print("Zona sinistra: ");
for (int i = 0; i < contSinistra; i++) {
System.out.print(sinistra[i] + " ");
}

System.out.println();

System.out.print("Zona centrale: ");
for (int i = 0; i < contCentrale; i++) {
System.out.print(centrale[i] + " ");
}

System.out.println();

System.out.print("Zona destra: ");
for (int i = 0; i < contDestra; i++) {
System.out.print(destra[i] + " ");
}

System.out.println();

System.out.println("Posti a sinistra: " + contSinistra);
System.out.println("Posti al centro: " + contCentrale);
System.out.println("Posti a destra: " + contDestra);

int occupati = contSinistra + contCentrale + contDestra;

System.out.println("Totale spettatori: " + occupati);
System.out.println("Posti liberi: " + postiLiberi());
System.out.println("Capienza totale: " + capienza);

System.out.println("------------------------------");
}

public static void main(String[] args) {

Scanner input = new Scanner(System.in);

System.out.print("Inserisci la capienza del cinema: ");
int capienza = input.nextInt();

if (capienza < 1 || capienza > 10000) {
System.out.println("Capienza non valida!");
input.close();
return;
}

Cinema cinema = new Cinema(capienza);

int scelta;

do {

System.out.println("\n===== GESTIONE CINEMA =====");
System.out.println("1 - Vendita biglietti");
System.out.println("2 - Stampa riepilogo");
System.out.println("0 - Termina programma");
System.out.print("Scelta: ");

scelta = input.nextInt();

switch (scelta) {

case 1:
System.out.print("Quanti biglietti vuoi vendere? ");
int quantita = input.nextInt();

cinema.vendiBiglietti(quantita);
break;

case 2:
cinema.stampaRiepilogo();
break;

case 0:
cinema.stampaRiepilogo();
System.out.println("Programma terminato!");
break;

default:
System.out.println("Scelta non valida!");
}

} while (scelta != 0);

input.close();
}
}
