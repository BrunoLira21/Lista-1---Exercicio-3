/*Programador: Bruno Lira
 * Data: 12/08/2025
 * Desafio: Crie uma função recursiva que exiba o resultado do fatorial
            de um número (Pela limitação da recursividade, o número de
            entrada deverá ser baixo para não dar estouro(limite de
            entrada = 12)):
            O código deve trazer como comentários:
            A condição de parada
            Como escrever a função para o termo n em função do termo anterior
*/
package Lista1;
import java.util.Scanner;

public class LT1_EX3 {
    public static void main (String[] args){
        Scanner ler = new Scanner(System.in);
        int num = 0;
        do{
        System.out.println("Vamos calcular o fatorial de qual número?");
        num = ler.nextInt();  
        } while (num > 12);
        int res = RecursivaFatorial(num);
        System.out.println(res);
    }
    
    public static int RecursivaFatorial (int n){//função que calcula o fatorial multiplicando
        if (n == 0){
            return 1; 
        } else {
        int fat = n;
            return fat * RecursivaFatorial(fat - 1);
        }
    }
    
    
}
