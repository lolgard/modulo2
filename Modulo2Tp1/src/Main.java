import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Alumno a = new Alumno(10.0,"manolo");
        Alumno b = new Alumno(6.0,"maria");
        Alumno c = new Alumno(8.0,"juan");
        ArrayList<Alumno> ar = new ArrayList<>();
        ar.add(a);
        ar.add(b);
        ar.add(c);
      for (Alumno alumno : ar){
          System.out.println(alumno);
      }

    }
}
