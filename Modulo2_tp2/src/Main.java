import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Productos p = new Productos();
        Set set = new HashSet<>();
        set.add(new Productos(123123,"jabon de manos para las manos"));
        set.add(new Productos(123123,"jabon de manos para las manos"));
        set.add(new Productos(243242,"chocolina galletas chocolate exquisitas"));
        set.add(new Productos(229932,"papel higienico pirulo, para el clo"));
        System.out.println(set);

    }
}
