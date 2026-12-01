import java.util.List;
import java.util.ArrayList;

public class App {

    private List<Voo> listaDeVoos = new ArrayList<Voo>();
    private List<Rota> listaDeRotas = new ArrayList<Rota>();


    public static void main(String[] args) throws Exception {
        
    }

    private void GerarRotas()
    {
        listaDeRotas.clear(); 
        for (ECidade origem : ECidade.values()) {
            for (ECidade destino : ECidade.values()) {
                if (origem != destino) {
                    listaDeRotas.add(Rota.criar(origem, destino));
                }
            }
        }
    }

    private void MostrarMenu()
    {
        System.out.println();
        System.out.println("==========================================");
        System.out.println("   XAVi - Xulambs Agência de Viagens");
        System.out.println("==========================================");
        for (EOpcaoMenu opcao : EOpcaoMenu.values()) {
            System.out.println(" " + opcao);
        }
        System.out.println("==========================================");
        System.out.print("Escolha uma opção: ");
    }

    private void LoopPrincipal()
    {

    }

    private void ProcurarVoos()
    {

    }

    private void CadastrarCliente()
    {

    }

    private void CriarBilhete()
    {

    }

    private void CadastrarVoo()
    {

    }

    private void ComprarBilhete()
    {
        
    }
}
