import javax.swing.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;

public class LectorTexto {
    public static void main(String[] args) {
        try {
            // Obtener la lista de archivos .txt en el directorio actual
            File directorio = new File(".");
            File[] archivos = directorio.listFiles((dir, name) -> name.toLowerCase().endsWith(".txt"));
            
            if (archivos == null || archivos.length == 0) {
                JOptionPane.showMessageDialog(null, 
                    "No se encontraron archivos .txt en la carpeta actual", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Leer el primer archivo .txt encontrado
            String contenido = Files.readString(archivos[0].toPath(), StandardCharsets.UTF_8);
            String[] lineas = contenido.split("\n");

            // Mostrar cada línea en una ventana emergente
            for (String linea : lineas) {
                linea = linea.trim(); // Eliminar espacios en blanco al inicio y final
                if (!linea.isEmpty()) { // Solo mostrar líneas no vacías
                    JOptionPane.showMessageDialog(null,
                        linea,
                        "Glimpse of Us",
                        JOptionPane.INFORMATION_MESSAGE);
                }
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(null,
                "Error al leer el archivo:\n" + ex.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE);
        }
    }
}