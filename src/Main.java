import java.util.Scanner;
//Importamos scanner para poder introducir un número
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese Un numero:");
        String num = sc.nextLine();
        //Utilizaremos la excepción try para que si el usuario introdzca una letra de error
        try{
            int n = Integer.parseInt(num);
            System.out.println("Has introducido el numero: ");
            System.out.println("El numero : " + n);
            //
        }catch (NumberFormatException e){
            System.out.println("ERROR "+ e.getMessage());
        }
    }
}