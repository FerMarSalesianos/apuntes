package generico;
import java.util.ArrayList;
public class SmartLink <T> {
    //arraylist de tipo T
    private ArrayList<T> list;

    public void add(T element) {
        list.add(element);
    }
    public void remove(T element) {
        list.remove(element);
    }
    public void insert(T element, int index) {
        list.add(index, element);
    }

    //muestra el contenido de la lista
    public void display() {
        for (T element : list) {
            System.out.println(element);
        }
    }

    //constructor
    public SmartLink() {
        list = new ArrayList<>();
    }
    
}
