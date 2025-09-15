import java.util.ArrayList;
import java.util.Scanner;

// ===== Entidade base =====
abstract class Conteudo {
    private String titulo;
    private String genero;
    private int ano;

    public Conteudo(String titulo, String genero, int ano) {
        this.titulo = titulo;
        this.genero = genero;
        this.ano = ano;
    }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }

    public int getAno() { return ano; }
    public void setAno(int ano) { this.ano = ano; }

    public abstract void exibirDetalhes();
}

// ===== Filme =====
class Filme extends Conteudo {
    private String diretor;

    public Filme(String titulo, String genero, int ano, String diretor) {
        super(titulo, genero, ano);
        this.diretor = diretor;
    }

    public String getDiretor() { return diretor; }
    public void setDiretor(String diretor) { this.diretor = diretor; }

    @Override
    public void exibirDetalhes() {
        System.out.println("🎬 Filme: " + getTitulo() + " (" + getAno() + ")");
        System.out.println("Gênero: " + getGenero());
        System.out.println("Diretor: " + diretor);
        System.out.println("---------------------------");
    }
}

// ===== Série =====
class Serie extends Conteudo {
    private int temporadas;

    public Serie(String titulo, String genero, int ano, int temporadas) {
        super(titulo, genero, ano);
        this.temporadas = temporadas;
    }

    public int getTemporadas() { return temporadas; }
    public void setTemporadas(int temporadas) { this.temporadas = temporadas; }

    @Override
    public void exibirDetalhes() {
        System.out.println("📺 Série: " + getTitulo() + " (" + getAno() + ")");
        System.out.println("Gênero: " + getGenero());
        System.out.println("Temporadas: " + temporadas);
        System.out.println("---------------------------");
    }
}

// ===== Repositório =====
class ConteudoRepository {
    private ArrayList<Conteudo> lista = new ArrayList<>();

    public void adicionar(Conteudo c) { lista.add(c); }
    public ArrayList<Conteudo> listar() { return lista; }

    public Conteudo buscarPorTitulo(String titulo) {
        for (Conteudo c : lista) {
            if (c.getTitulo().equalsIgnoreCase(titulo)) {
                return c;
            }
        }
        return null;
    }

    public boolean remover(String titulo) {
        Conteudo c = buscarPorTitulo(titulo);
        if (c != null) {
            lista.remove(c);
            return true;
        }
        return false;
    }
}

// ===== Serviço =====
class ConteudoService {
    private ConteudoRepository repo = new ConteudoRepository();

    public void cadastrarFilme(String titulo, String genero, int ano, String diretor) {
        repo.adicionar(new Filme(titulo, genero, ano, diretor));
    }

    public void cadastrarSerie(String titulo, String genero, int ano, int temporadas) {
        repo.adicionar(new Serie(titulo, genero, ano, temporadas));
    }

    public void listar() {
        if (repo.listar().isEmpty()) {
            System.out.println("Nenhum conteúdo cadastrado.");
        } else {
            for (Conteudo c : repo.listar()) {
                c.exibirDetalhes();
            }
        }
    }

    public void buscar(String titulo) {
        Conteudo c = repo.buscarPorTitulo(titulo);
        if (c != null) {
            c.exibirDetalhes();
        } else {
            System.out.println("❌ Conteúdo não encontrado.");
        }
    }

    public void remover(String titulo) {
        if (repo.remover(titulo)) {
            System.out.println("✅ Conteúdo removido.");
        } else {
            System.out.println("❌ Não foi possível remover.");
        }
    }
}

// ===== Menu Principal =====
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ConteudoService service = new ConteudoService();
        int opcao;

        do {
            System.out.println("\n===== 🎥 Filmes & Séries App =====");
            System.out.println("1. Cadastrar Filme");
            System.out.println("2. Cadastrar Série");
            System.out.println("3. Listar conteúdos");
            System.out.println("4. Buscar por título");
            System.out.println("5. Remover conteúdo");
            System.out.println("0. Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Título: ");
                    String tf = sc.nextLine();
                    System.out.print("Gênero: ");
                    String gf = sc.nextLine();
                    System.out.print("Ano: ");
                    int af = sc.nextInt(); sc.nextLine();
                    System.out.print("Diretor: ");
                    String d = sc.nextLine();
                    service.cadastrarFilme(tf, gf, af, d);
                    break;
                case 2:
                    System.out.print("Título: ");
                    String ts = sc.nextLine();
                    System.out.print("Gênero: ");
                    String gs = sc.nextLine();
                    System.out.print("Ano: ");
                    int as = sc.nextInt();
                    System.out.print("Temporadas: ");
                    int temp = sc.nextInt(); sc.nextLine();
                    service.cadastrarSerie(ts, gs, as, temp);
                    break;
                case 3:
                    service.listar();
                    break;
                case 4:
                    System.out.print("Digite o título: ");
                    String bt = sc.nextLine();
                    service.buscar(bt);
                    break;
                case 5:
                    System.out.print("Digite o título: ");
                    String rt = sc.nextLine();
                    service.remover(rt);
                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);

        sc.close();
    }
          }
