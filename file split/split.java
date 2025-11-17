import java.io.*;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class split {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== SPLIT FILE ===");
        System.out.print("Masukkan path file input: ");
        String inputPath = scanner.nextLine();

        System.out.print("Berapa baris pada file output ");
        int linesPerFile = scanner.nextInt();

        try {
            splitFile(inputPath, linesPerFile);
            System.out.println("Pemotongan selesai. File berhasil dibuat!");
        } catch (Exception e) {
            System.out.println("Terjadi error: " + e.getMessage());
        }
    }

    public static void splitFile(String inputPath, int linesPerFile) throws IOException {

        BufferedReader reader = new BufferedReader(new FileReader(inputPath));
        Queue<String> queue = new LinkedList<>();

        String line;
        int fileIndex = 1;
        int count = 0;

        while ((line = reader.readLine()) != null) {
            queue.add(line);
            count++;

            // Kalau baris dalam file sudah memenuhi inputan user, buat file baru
            if (count == linesPerFile) {
                writeToFile(queue, fileIndex);
                fileIndex++;
                count = 0;
                queue.clear();
            }
        }

        // Jika masih ada sisa text yang belum dipisah
        if (!queue.isEmpty()) {
            writeToFile(queue, fileIndex);
        }

        reader.close();
    }

    private static void writeToFile(Queue<String> queue, int fileIndex) throws IOException {
        String outputFileName = "hasil potong" + fileIndex + ".txt";
        BufferedWriter writer = new BufferedWriter(new FileWriter(outputFileName));

        while (!queue.isEmpty()) {
            writer.write(queue.poll());
            writer.newLine();
        }

        writer.close();
        System.out.println("File dibuat: " + outputFileName);
    }
}
