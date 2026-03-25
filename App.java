//Nome: Marcos Schuart Nobre de Lima Palhares
//Matrícula: 1261931350

import java.util.*;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner leia = new Scanner(System.in);

        int ladoA,ladoB,ladoC;
        
        System.out.println("Digite o valor do lado A: ");
        ladoA = leia.nextInt();
        
        System.out.println("Digite o valor do lado B: ");
        ladoB = leia.nextInt();

        System.out.println("Digite o valor do lado C: ");
        ladoC = leia.nextInt();

        if(ladoA==ladoB && ladoB==ladoC){
            System.out.println("Triângulo Equilátero!");
        } else if(ladoA==ladoB || ladoB==ladoC) {
            System.out.println("Triângulo Isóceles!");
        } else{
            System.out.println("Triângulo Escaleno!");
        }
    }
}
