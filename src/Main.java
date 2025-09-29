import java.io.File;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        File f = new File("ListaComuni.CSV");
        Scanner scanner = new Scanner(System.in);
        try{
            Scanner leggi = new Scanner(f);
            while(leggi.hasNextLine()){
                String linea = leggi.nextLine();
                System.out.println(linea);
            }
            leggi.close();
        } catch (Exception e) {
            System.out.println("File dati non trovato");
        }
        scanner.close();
        
    }
}
/* 
un database è un insieme di archivi in 
relazione tra loro, organizzati per essere
facilmente consultabili da più utenti contemporaneamente

un archivio è un inseme di record(registrazioni)
un record è un insieme di campi
un file è un contenitore di byte
i file vivono dentro le memorie di massa

i file csv permettono di mettere un archivio dentro un file di testo

SQL è un linguaggio per interrogare database di tipo relazionale
 */