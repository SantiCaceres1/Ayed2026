package tp1.ejercicio9;
import java.util.*;

public class TestBalanceo {
	
	public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        
        System.out.println("Ingrese la cadena de paréntesis, corchetes o llaves a verificar:");
        String input = s.nextLine();
        
        if (esBalanceado(input)) {
            System.out.println("La cadena está balanceada.");
        } else {
            System.out.println("La cadena NO está balanceada.");
        }
        
        s.close();
    }

    public static boolean esBalanceado(String s) {
        if (s.isEmpty()) {
            return true;
        }

        Stack<Character> pila = new Stack<>();

        for (int i = 0; i < s.length(); i++) {
            char actual = s.charAt(i);

            // Si es un símbolo de apertura, lo apilamos 
            if (actual == '(' || actual == '[' || actual == '{') {
                pila.push(actual);
            } 
            // Si es un símbolo de cierre 
            else if (actual == ')' || actual == ']' || actual == '}') {
                
                // Si la pila está vacía, hay un cierre sin apertura previa
                if (pila.isEmpty()) {
                    return false;
                }

                // Sacamos el tope para comparar
                char tope = pila.pop();

                // Verificamos si son pareja
                if (!esPareja(tope, actual)) {
                    return false;
                }
            }
        }

        // Al final, la pila debe quedar vacía para estar balanceado 
        return pila.isEmpty();
    }

    private static boolean esPareja(char apertura, char cierre) {
        return (apertura == '(' && cierre == ')') ||
               (apertura == '[' && cierre == ']') ||
               (apertura == '{' && cierre == '}');
    }
}
