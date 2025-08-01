import java.util.Scanner;

public class CalculoIMC {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        double peso, altura, imc;
        System.out.println("Digite seu peso: ");
        peso= leitor.nextDouble();
        System.out.println("Digite sua altura: ");
        altura = leitor.nextDouble();

        imc  = peso/(altura*altura);

        if (imc <= 18.5){
            System.out.println("Seu IMC é: "+imc+" você está abaixo do peso");
        }
        else{
            if (imc <= 24.9){
                System.out.println("Seu IMC é: "+imc+" você está normal");
            }
            else{
                if (imc <=29.9){
                    System.out.println("Seu IMC é: "+imc+" você está Sobrepeso");
                }
                else{
                    if (imc >=30){
                        System.out.println("Seu IMC é: "+imc+" você está obeso");
                    }
                }
            }
        }
    }
}
