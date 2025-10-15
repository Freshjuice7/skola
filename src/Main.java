//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        DatabazeStudentu databaze = new DatabazeStudentu();

        try{
            databaze.pridej(1,"pepa",2.5);
            databaze.pridej(2,"kaja",5);
            databaze.vypis();
            databaze.najdi(3);
        }
        catch(Exception e){
            System.out.println(e);
        }
    }
}