import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        // Numele fișierelor de intrare și ieșire
        String inputFile ="C:\\Users\\Andreea\\OneDrive\\Desktop\\Nume.txt";
        String outputFile = "nume_sortate.txt";

        // Listă pentru stocarea numelor
        List<String> nume = new ArrayList<>();

        // Citirea fișierului de intrare
        try (BufferedReader br = new BufferedReader(new FileReader(inputFile))) {
            String linie;
            while ((linie = br.readLine()) != null) {
                if (!linie.trim().isEmpty()) { // evită liniile goale
                    nume.add(linie.trim());
                }
            }
        } catch (IOException e) {
            System.out.println("Eroare la citirea fișierului: " + e.getMessage());
            return;
        }

        // Sortarea listei în ordine alfabetică
        Collections.sort(nume);

        // Scrierea numelor sortate în fișierul de ieșire
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(outputFile))) {
            for (String n : nume) {
                bw.write(n);
                bw.newLine();
            }
            System.out.println("Numele au fost sortate și scrise în " + outputFile);
        } catch (IOException e) {
            System.out.println("Eroare la scrierea fișierului: " + e.getMessage());
        }
    }
}
