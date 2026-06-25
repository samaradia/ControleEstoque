public class Estoque {

    String nome;
    int quantidade;

    void vender(int qtdVentida){
        if(qtdVentida <= quantidade){
            quantidade -= qtdVentida;
            System.out.printf("Venda realizada. Estoque restante de %s: %d%n", nome,quantidade);
        } else {
            System.out.println("Estoque insuficiente");
        }
    }

}
