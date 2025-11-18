import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner ler = new Scanner(System.in);

        int escolha=5;

        System.out.println("o man escolhe um numero de 1 a 3");
            escolha = ler.nextInt();

        
        if (escolha==1){
            System.out.println("legal, o primeiro numero, agora vaza ");
         }else
         if (escolha==2){
            System.out.println("legal, um numero par, agora vaza");
         }else
         if (escolha==3){
            System.out.println("legal, o ultimo numero, agora vaza");}
        else{
            System.out.println("escolhe certo rapaz");
           
        }
         
    }
}
