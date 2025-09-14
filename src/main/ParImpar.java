package main;

//aqui o tipo scanner é a biblioteca que colhe os dados do usuario
import java.util.Scanner; 

public class ParImpar {

    
    public static void main(String[] args) {
//        aqui eu defino um nome pro Scanner, o nome foi " s ", em seguida gero um new scanner.
        Scanner s = new Scanner(System.in);
        
        System.out.println("Bem vindo(a) ao App verificador de número Par e Ímpar.");
        System.out.println("Digite um número e saiba se ele é Par ou Ímpar: ");
//        quando é necessário colher um valor/dado do usuário, colocamos o scanner em ação, de acordo com a variavel que criamos e o tipo primitivo.
        int num1 = s.nextInt();
        
//        aqui gerei uma condição onde, se o número, quando dividido por 2, o restante for 0, ele é par, senão, ele é ímpar.
        if (num1 % 2 == 0) {
            System.out.println("O número é Par.");
        } else {
            System.out.println("O número é Ímpar.");
        }
        
    }
    
}
