
package exerc4;


public class Exerc4 {

  
    public static void main(String[] args) {
        String frase = "Gremio lixo vai cair.";

        int tamanho = frase.length();
        System.out.println("Tamanho da frase: " + tamanho);

        String maiuscula = frase.toUpperCase();
        System.out.println("Maiúsculas: " + maiuscula);

        String minuscula = frase.toLowerCase();
        System.out.println("Minúsculas: " + minuscula);

        String substring = frase.substring(1);
        System.out.println("Substring extraída: " + substring);
    }
}
    
    

