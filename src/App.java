import java.util.LinkedList;
import generico.SmartLink;
import java.util.Stack;
import java.util.HashSet;
import java.util.Map;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
public class App {
    public static void main(String[] args) {
        
        //tipos genericos
        SmartLink<String> smartLink = new SmartLink<>();
        smartLink.add("Hello");
        smartLink.add("World");
        smartLink.insert("Java", 1);
        smartLink.remove("Hello");
        smartLink.display();

        SmartLink<Integer> smartLinkInt = new SmartLink<>();
        smartLinkInt.add(1);
        smartLinkInt.add(2);
        smartLinkInt.insert(3, 1);
        smartLinkInt.remove(1);
        smartLinkInt.display();

        //ejemplo pila
        Stack<String> stack = new Stack<>();
        stack.push("Sergio");
        stack.push("Adonai");
        stack.push("Nick");
        System.out.println("Top of stack: " + stack.peek());
        System.out.println("Popped from stack: " + stack.pop());
        System.out.println("Top of stack after pop: " + stack.peek());

        //ejemplo de cola
        LinkedList<String> queue = new LinkedList<>();
        queue.add("Sergio");
        queue.add("Adonai");
        queue.add("Nick");
        System.out.println("Front of queue: " + queue.peek());
        System.out.println("Removed from queue: " + queue.poll());
        System.out.println("Front of queue after poll: " + queue.peek());


        //ejemplo de un set
        HashSet<String> set = new HashSet<>();
        set.add("Sergio");
        set.add("Adonai");
        set.add("Nick");
        set.add("Sergio"); // No se añadirá porque los sets no permiten duplicados
        System.out.println("Set: " + set);

        //ejemplo de un map
            Map<String, Integer> map = new java.util.HashMap<>();
            map.put("Sergio", 30);
            map.put("Adonai", 25);
            map.put("Nick", 28);
            //mostrar el valor asociado a una clave
            System.out.println("Edad de Sergio: " + map.get("Sergio"));
            //mostrar todas las claves y valores
            for (Map.Entry<String, Integer> entry : map.entrySet()) {
                System.out.println(entry.getKey() + ": " + entry.getValue());
            }
            //eliminar una clave-valor
            map.remove("Adonai");
            System.out.println("Map después de eliminar Adonai: " + map);

        //lectura y escritura de archivos

        //creamos un archivo de texto
        String content = "Hola, este es un archivo de texto.";
        Path filePath = Path.of("archivo.txt");
        try {
            //escribimos el contenido en el archivo
            Files.writeString(filePath, content);
            //leemos el contenido del archivo
            String fileContent = Files.readString(filePath);
            System.out.println("Contenido del archivo: " + fileContent);
        } catch (IOException e) {
            e.printStackTrace();
        }

        //leemos un archivo grande y contamos las palabras
        Path largeFilePath = Path.of("quijote.txt");
        try {
            String largeFileContent = Files.readString(largeFilePath);
            String[] words = largeFileContent.split("\\s+");
            System.out.println("Número de palabras en el archivo grande: " + words.length);
        } catch (IOException e) {
            e.printStackTrace();
        }
        //mostramos por pantalla el contenido del archivo grande
        try {
            String largeFileContent = Files.readString(largeFilePath);
            System.out.println("Contenido del archivo grande:\n" + largeFileContent);
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

}


