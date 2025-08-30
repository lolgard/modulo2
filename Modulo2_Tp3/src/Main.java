import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        Curso curso = new Curso();
        HashMap<Integer, Curso> codigo = new HashMap<>();
        codigo.put(1,new Curso("tecnologia","arabeia"));
        codigo.put(2,new Curso("matematica","molina"));
        codigo.put(4,new Curso("lengua","salasa"));
        codigo.put(3,new Curso("geologia","carmon"));
        codigo.put(1,new Curso("tecnologia","arabeia"));

        System.out.println("\nHashMap:");
        for (Map.Entry<Integer,Curso> entry:codigo.entrySet()){
            System.out.println(entry.getValue()+", codigo: "+entry.getKey());
        }

    }
}
