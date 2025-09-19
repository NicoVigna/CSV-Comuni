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