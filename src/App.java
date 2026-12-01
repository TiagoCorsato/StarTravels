package src;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;
import java.util.Set;

public class App {

    public static final double COMISSAO = 0.06;

    private final List<Bilhete> listaDeBilhetes = new ArrayList<Bilhete>();
    private final List<Cliente> listaDeClientes = new ArrayList<Cliente>();
    private final List<Rota> listaDeRotas = GerarRotas();
    private final List<Voo> listaDeVoos = new ArrayList<Voo>();

    private final Scanner entrada = new Scanner(System.in);
    
    public static void main(String[] args) throws Exception {
        new App().LoopPrincipal();
    }

    private List<Rota> GerarRotas() {
        List<Rota> rotas = new ArrayList<Rota>();
        for (ECidade origem : ECidade.values()) {
            for (ECidade destino : ECidade.values()) {
                if (origem != destino) {
                    String codigo = String.format("%02d%02d", origem.getCodigo(), destino.getCodigo());
                    rotas.add(new Rota(codigo, origem, destino));
                }
            }
        }
        return rotas;
    }

    private int MostrarMenu() {
        System.out.println();
        System.out.println("===== XAVI =====");
        System.out.println("1 - Cadastrar cliente");
        System.out.println("2 - Cadastrar voo");
        System.out.println("3 - Procurar voos");
        System.out.println("4 - Criar bilhete");
        System.out.println("5 - Comprar bilhete");
        System.out.println("0 - Sair");
        System.out.print("Escolha: ");
        return Integer.parseInt(entrada.nextLine().trim());
    }

    private void LoopPrincipal() {
        int opcao = -1;
        while (opcao != 0) {
            try {
                opcao = MostrarMenu();
                switch (opcao) {
                    case 1 -> CadastrarCliente();
                    case 2 -> CadastrarVoo();
                    case 3 -> ProcurarVoos();
                    case 4 -> CriarBilhete();
                    case 5 -> ComprarBilhete();
                    case 0 -> System.out.println("Até logo!");
                    default -> System.out.println("Opção inválida.");
                }
            } catch (Exception e) {
                System.out.println("CONTATE UM DESENVOLVEDOR DO APP!");
                System.out.println("Erro: " + e.getMessage());
            }
        }
    }

    private void CadastrarCliente() {
        System.out.print("Nome: ");
        String nome = entrada.nextLine().trim();
        System.out.print("Sobrenome: ");
        String sobrenome = entrada.nextLine().trim();
        Cliente cliente = new Cliente(nome, sobrenome);
        listaDeClientes.add(cliente);
        System.out.println("Cliente cadastrado.");
        return;
    }

    private void CadastrarVoo() {
        boolean erroNoCodigoRota;
        Rota rotaBuscada = null;
        do{
            printRotas();
            System.out.println("Escolha entre os CÓDIGOS de rota disponíveis:");
            String codigoRota = entrada.nextLine().trim();

            erroNoCodigoRota = codigoRota == null || codigoRota.isEmpty() || buscarRota(codigoRota) == null;

            if(erroNoCodigoRota){
                System.out.println("Um dos seguintes problemas ocorreu:");
                System.out.println("- O código de rota é nulo ou vazio");
                System.out.println("- Não foi encontrada uma rota com o código informado");
                System.out.println("Tente novamente: ");
            }
            else{
                rotaBuscada = buscarRota(codigoRota);
            }
        }while (erroNoCodigoRota);

        System.out.print("Qual a data de partida (dd/mm/aaaa): ");
        LocalDate data = lerData();
        System.out.print("Preço base: ");
        double precoBase = Double.parseDouble(entrada.nextLine().trim().replace(',', '.'));
        Voo voo = new Voo(rotaBuscada, data, precoBase);
        listaDeVoos.add(voo);
        System.out.println("Voo " + voo.getCodigo() + " cadastrado em " + data + ".");
        return;
    }

    private void ProcurarVoos() {
        boolean erroNoCodigoRota;
        Rota rotaBuscada = null;
        do{
            printRotas();
            System.out.println("Escolha entre os CÓDIGOS de rota disponíveis:");
            String codigoRota = entrada.nextLine().trim();

            erroNoCodigoRota = codigoRota == null || codigoRota.isEmpty() || buscarRota(codigoRota) == null;

            if(erroNoCodigoRota){
                System.out.println("Um dos seguintes problemas ocorreu:");
                System.out.println("- O código de rota é nulo ou vazio");
                System.out.println("- Não foi encontrada uma rota com o código informado");
                System.out.println("Tente novamente: ");
            }
            else{
                rotaBuscada = buscarRota(codigoRota);
            }
        }while (erroNoCodigoRota);

        System.out.print("Data de Inicio da Busca (dd/mm/aaaa): ");
        LocalDate dataDeInicio = lerData();
        System.out.print("Data de Fim da Busca (dd/mm/aaaa): ");
        LocalDate dataDeFim = lerData();
        List<Voo> listaDeVoosBuscados = buscarVoos(rotaBuscada, dataDeInicio, dataDeFim);
        if (listaDeVoosBuscados.isEmpty()) {
            System.out.println("Nenhum voo disponível para essa busca.");
        }
        else{
            System.out.println("Voos disponíveis:");
            printListaDeVoos(listaDeVoosBuscados);
        }
        return;
    }

    private void CriarBilhete() {
        // Verifica se há voos cadastrados
        if (listaDeVoos.isEmpty()) {
            System.out.println("Nenhum voo cadastrado, chame a opção 2 primeiro.");
            return;
        }
        
        //Imprime a lista de voos disponíveis e solicita ao usuário que escolha os voos para o bilhete
        printListaDeVoos(listaDeVoos);
        System.out.print("Digite os números dos voos que quer adicionar ao bilhete, em sequência (ex.: 1 2 3 4...): ");
        String[] partes = entrada.nextLine().trim().split("\\s+");
        // Loop para garantir que nenhum dos voos escolhidos esteja lotado
        for (int i = 0; i < partes.length; i++) {
            Voo v = listaDeVoos.get(Integer.parseInt(partes[i]) - 1);
            if(!v.podeReservarAssento()){
                System.out.printf("Voo %s lotado, não foi possível adicioná-lo ao bilhete.", v.getCodigo());
                System.out.println("Retornando ao menu...");
                return;
            }
            if (i+1 < partes.length) {
                Voo proximoVoo = listaDeVoos.get(Integer.parseInt(partes[i+1]) - 1);
                long dias = ChronoUnit.DAYS.between(v.getData(), proximoVoo.getData());
                boolean mesmaCidade = v.getRota().getCidadeDestino() == proximoVoo.getRota().getCidadeOirgem();
                if (!mesmaCidade || dias < 0) {
                    System.out.printf("Voo %s não é elegível para o voo %s, não foi possível adicioná-lo ao bilhete.", v.getCodigo(), proximoVoo.getCodigo());
                    System.out.println("Retornando ao menu...");
                    return;
                }
            }
        }

        // Agora com o voo conferido ele adiciona o passageiro ao voo e cria o bilhete
        Bilhete bilhete = new Bilhete();
        for (String parte : partes) {
            Voo v = listaDeVoos.get(Integer.parseInt(parte) - 1);
            v.reservarAssento();
            bilhete.adicionarVoo(v);
        }


        System.out.printf("Bilhete criado, preço de venda %.2f. Use a opção 5 para comprá-lo.%n",
                bilhete.calcularPrecoVenda(COMISSAO));

        listaDeBilhetes.add(bilhete);
        return;
    }

    private void ComprarBilhete() {
        if (listaDeBilhetes.isEmpty()) {
            System.out.println("Nenhum bilhete criado. Use a opção 4 primeiro.");
            return;
        }
        if (listaDeClientes.isEmpty()) {
            System.out.println("Nenhum cliente cadastrado. Use a opção 1 primeiro.");
            return;
        }

        // Loop para garantir que o bilhete seja válido
        boolean erroNoBilhete;
        Bilhete bilheteResgatado = null;
        do{
            printBilhetes();
            System.out.print("Digite o número de registro do bilhete: ");
            String registroBilhete = entrada.nextLine().trim();

            erroNoBilhete = registroBilhete == null || registroBilhete.isEmpty() || buscarBilhete(registroBilhete) == null;
            if(erroNoBilhete){
                System.out.println("Um dos seguintes problemas ocorreu:");
                System.out.println("- O número de registro do bilhete é nulo ou vazio");
                System.out.println("- Já existe um bilhete com o número de registro informado");
                System.out.println("Tente novamente: ");
            }
            else{
                bilheteResgatado = buscarBilhete(registroBilhete);
            }
        }while(erroNoBilhete);
        
        // Loop para garantir que o cliente seja válido
        boolean erroNoCliente;
        Cliente clienteResgatado = null;
        do{
            printClientes();
            System.out.print("Digite o número de registro do cliente: ");
            String registroCliente = entrada.nextLine().trim();
            
            erroNoCliente = registroCliente == null || registroCliente.isEmpty() || buscarCliente(registroCliente) == null;
            if(erroNoCliente){
                System.out.println("Um dos seguintes problemas ocorreu:");
                System.out.println("- O número de registro do cliente é nulo ou vazio");
                System.out.println("- Já existe um cliente com o número de registro informado");
                System.out.println("Tente novamente: ");
            }
            else{
                clienteResgatado = buscarCliente(registroCliente);
            }
        }while(erroNoCliente);

        // Adiciona o bilhete ao cliente
        clienteResgatado.comprarBilhete(bilheteResgatado);

        // Exibe a mensagem de sucesso com o nome do cliente e o preço do bilhete
        System.out.printf("Bilhete comprado por %s %s, preço %.2f.\n",
                clienteResgatado.getNome(), clienteResgatado.getSobrenome(), bilheteResgatado.calcularPrecoVenda(COMISSAO));
                
        return;
    }

    // Imagina todas as combinações possíveis de voos a partir de uma origem, destino e data, respeitando as regras de elegibilidade.
    private List<Bilhete> combinacoes(ECidade origem, ECidade destino, LocalDate data) {
        List<Bilhete> resultado = new ArrayList<Bilhete>();
        for (Voo primeiro : listaDeVoos) {
            if (primeiro.getRota().getCidadeOirgem() == origem && primeiro.getData().equals(data)) {
                List<Voo> trecho = new ArrayList<Voo>();
                trecho.add(primeiro);
                expandir(trecho, destino, resultado);
            }
        }
        return resultado;
    }

    // Funcão Recursiva para expandir recursivamente a sequência de voos, respeitando as regras de elegibilidade.
    private void expandir(List<Voo> trecho, ECidade destino, List<Bilhete> resultado) {
        Voo ultimo = trecho.get(trecho.size() - 1);
        ECidade atual = ultimo.getRota().getCidadeDestino();
        if (atual == destino) {
            Bilhete b = new Bilhete();
            for (Voo v : trecho) {
                b.adicionarVoo(v);
            }
            resultado.add(b);
            return;
        }
        Set<ECidade> visitadas = EnumSet.noneOf(ECidade.class);
        for (Voo v : trecho) {
            visitadas.add(v.getRota().getCidadeOirgem());
            visitadas.add(v.getRota().getCidadeDestino());
        }
        for (Voo proximo : listaDeVoos) {
            if (proximo.getRota().getCidadeOirgem() != atual || visitadas.contains(proximo.getRota().getCidadeDestino())) {
                continue;
            }
            long dias = ChronoUnit.DAYS.between(ultimo.getData(), proximo.getData());
            if (dias < 0 || dias > 1) {
                continue;
            }
            List<Voo> novo = new ArrayList<Voo>(trecho);
            novo.add(proximo);
            expandir(novo, destino, resultado);
        }
    }

    private LocalDate lerData() {
        return LocalDate.parse(entrada.nextLine().trim(), DateTimeFormatter.ofPattern("dd/MM/uuuu"));
    }

    private Bilhete buscarBilhete(String registro) {
        for (Bilhete b : listaDeBilhetes) {
            if (registro.equals(String.valueOf(b.getCodigo()))) {
                return b;
            }
        }
        return null;
    }

    private Cliente buscarCliente(String registro) {
        for (Cliente c : listaDeClientes) {
            if (c.getNumeroRegistro().equals(registro)) {
                return c;
            }
        }
        return null;
    }

    private Rota buscarRota(String codigoRota) {
        for (Rota r : listaDeRotas) {
            if (r.getCodigo().equals(codigoRota)) {
                return r;
            }
        }
        return null;
    }

    private List<Voo> buscarVoos(Rota rota, LocalDate dataDeInicio, LocalDate dataDeFim) {
        List<Voo> resultado = new ArrayList<>();
        for (Voo v : listaDeVoos) {
            if (v.getRota() == rota && !v.getData().isBefore(dataDeInicio) && !v.getData().isAfter(dataDeFim)) {
                resultado.add(v);
            }
        }
        return resultado;
    }

    private void printBilhetes() {
        for (int i = 0; i < listaDeBilhetes.size(); i++) {
            Bilhete b = listaDeBilhetes.get(i);
            System.out.printf("%d - Número de registro: %s\n", i+1, b.getCodigo());
            for (int j = 0; j < b.getVoos().size(); j++) {
                Voo v = b.getVoos().get(j);
                System.out.printf("\t%d - Voo: %s - De: %s -> Para: %s - Dia: %s - Preço base: %.2f\n",
                j+1, v.getCodigo(), v.getRota().getCidadeOirgem(), v.getRota().getCidadeDestino(), v.getData(), v.getPrecoBase());
            }
            System.out.printf("\tPreço de venda: %.2f%n", b.calcularPrecoVenda(COMISSAO));
        }
    }

    private void printClientes() {
        for (int i = 0; i < listaDeClientes.size(); i++) {
            Cliente c = listaDeClientes.get(i);
            System.out.printf("%d - Número de registro: %s\n"
            + "\tNome: %s %s%n", i+1, c.getNumeroRegistro(), c.getNome(), c.getSobrenome());
        }
    }

    private void printListaDeVoos(List<Voo> lista) {
        Voo v;
        for (int i = 0; i < lista.size(); i++) {
            v = lista.get(i);
            System.out.printf("Voo - %d - CÓDIGO DE VOO: %s\n" + 
            "\tDe: %s -> Para:%s\n" + 
            "\tDia: %s\n" + 
            "\tPreço Final: %.2f%n",
            i+1, v.getCodigo(), v.getRota().getCidadeOirgem(), v.getRota().getCidadeDestino(), v.getData(), v.getPrecoBase()+v.getPrecoBase()*COMISSAO);
        }
    }

    private void printRotas() {
        for (int i = 0; i < listaDeRotas.size(); i++) {
            Rota r = listaDeRotas.get(i);
            System.out.printf("%d - CÓDIGO DE ROTA: %s\n" + 
            "\tDe: %s -> Para: %s\n",
            i, r.getCodigo(), r.getCidadeOirgem(), r.getCidadeDestino());
        }
    }
}
