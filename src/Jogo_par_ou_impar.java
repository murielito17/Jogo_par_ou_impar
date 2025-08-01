import java.util.Random;
import java.util.Scanner;

public class Jogo_par_ou_impar {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        Random gerador = new Random();
        int valorUsuario,valorPC, valorTotal;
        int pcCont = 0, usuCont = 0;
        String usu = "", ganhador = "",pc="", parar = "N";

        while (parar.equalsIgnoreCase("N")) {
            System.out.printf("%s%nVAMOS JOGAR PAR OU ÍMPAR%n%s", ("=-".repeat(15)), ("=-".repeat(15)));
            while (!usu.equalsIgnoreCase("P") && !usu.equalsIgnoreCase("I")) {
                System.out.print("\nEscolha Par ou Ímpar [P/I]: ");
                usu = sc.next().toUpperCase();
            }

            if (usu.equalsIgnoreCase("P")) {
                pc = "Ímpar";
                usu = "Par";
            } else if (usu.equalsIgnoreCase("I")) {
                pc = "Par";
                usu = "Ímpar";
            } else {
                System.out.print("ERRO");
            }
            System.out.printf("Certo, você escolheu %s então fiquei com %s.%nEscolha um numero agora: ", usu, pc);
            while (!sc.hasNextInt()) {
                System.out.print("Valor inválido! Por favor, digite um número inteiro:");
                sc.next();
            }
            valorUsuario = sc.nextInt();
            valorPC = gerador.nextInt(1000);
            valorTotal = valorPC+valorUsuario;
            if (valorTotal %2 == 1) {
                //impar ganha
                if (pc == "Ímpar"){
                    ganhador = "eu ganhei";
                    pcCont++;

                }else {
                    ganhador = "você ganhou";
                    usuCont++;
                }
            } else if (valorTotal % 2 == 0) {
                //Par ganha
                if (pc == "Par"){
                    ganhador = "eu ganhei";
                    pcCont++;

                }else {
                    ganhador = "você ganhou";
                    usuCont++;
                }
            }
            System.out.printf("Você escolheu %s e numero %d e eu fiquei com %s e escolhi numero %d, o total é %d, %s. ",usu,valorUsuario,pc,valorPC, valorTotal, ganhador);
            System.out.printf("O placar segue sendo:%n%d Vitorias para você.%n%d Vitorias para mim.",usuCont, pcCont);
            System.out.println("\nQuer parar? [S/N]: ");
            parar = sc.next().toUpperCase();
        }
        sc.close();

    }
}
