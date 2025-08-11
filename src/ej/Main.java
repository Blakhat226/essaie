package ej;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
      try{
          Porte porte = new Porte(1,1,1,true);
          porte.Verouille();

      } catch (PorteVerrouilleException e) {
          System.out.println("La porte es déja vérouiller");
      }
      Porte porte2 = new Porte(1,1,1,false);
      System.out.println(porte2.estVerouille());
    }
}