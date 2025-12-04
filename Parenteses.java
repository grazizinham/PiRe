import java.util.Stack;

public class Parenteses {

    public static boolean estaoParentesesBalanceados(String expressao) {
        Stack<Character> pilha = new Stack<>();

     
        for (int i = 0; i < expressao.length(); i++) {
            char caractere = expressao.charAt(i);
            if (caractere == '(') {
                pilha.push(caractere);
            }
            else if (caractere == ')') {
                if (pilha.isEmpty()) {
                    return false;
                }
                pilha.pop();
            }
        }
        return pilha.isEmpty();
    }

    public static void main(String[] args) {
        String exp1 = "((A+B)*(C+D))"; 
        String exp2 = "((A+B) * C + D"; 
        String exp3 = ")A+B(";          

        System.out.println("Expressão 1: " + exp1 + " -> Balanceado? " + estaoParentesesBalanceados(exp1));
        System.out.println("Expressão 2: " + exp2 + " -> Balanceado? " + estaoParentesesBalanceados(exp2));
        System.out.println("Expressão 3: " + exp3 + " -> Balanceado? " + estaoParentesesBalanceados(exp3));
    }
}