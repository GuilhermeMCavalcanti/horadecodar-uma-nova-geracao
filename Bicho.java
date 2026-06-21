class Bicho {
    private String nome;
    private int nivelDeFome = 50;
    private int nivelFelicidade = 50;
    private int nivelCansaco = 0;
    private int idade = 0;

    // Construtor para inicializar o nome do bicho
    public Bicho(String nome) {
        this.nome = nome;
    }

    public void alimentar() {
        nivelDeFome -= 10;
        if (nivelDeFome < 0) {
            nivelDeFome = 0;
        }
        System.out.println(this.nome + " foi alimentado. O nível de fome diminuiu.");
    }

    public void brincar() {
        nivelFelicidade += 10;
        nivelCansaco += 15;
        if (nivelFelicidade > 100) {
            nivelFelicidade = 100;
        }
        System.out.println(this.nome + " está brincando e se sentindo mais feliz (mas também mais cansado).");
    }

    public void descansar() {
        nivelCansaco -= 20;
        if (nivelCansaco < 0) {
            nivelCansaco = 0;
        }
        System.out.println(this.nome + " descansou e está menos cansado.");
    }

    public void verificarStatus() {
        System.out.println("Status atual de " + this.nome + ":");
        System.out.println("Idade: " + this.idade);
        System.out.println("Nível de fome: " + this.nivelDeFome);
        System.out.println("Nível de felicidade: " + this.nivelFelicidade);
        System.out.println("Nível de cansaço: " + this.nivelCansaco);
    }

    // Simula a passagem de um ciclo de tempo
    public void passarTempo() {
        nivelDeFome += 3;
        nivelFelicidade -= 3;
        nivelCansaco += 10;
        idade += 1;

        if (nivelFelicidade < 0) {
            nivelFelicidade = 0;
        }

        System.out.println(this.nome + " está ficando mais faminto, cansado e um pouco menos feliz com o passar do tempo. (Idade: " + idade + ")");
    }


    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getNivelDeFome() {
        return nivelDeFome;
    }

    public void setNivelDeFome(int nivelDeFome) {
        this.nivelDeFome = nivelDeFome;
    }

    public int getNivelFelicidade() {
        return nivelFelicidade;
    }

    public void setNivelFelicidade(int nivelFelicidade) {
        this.nivelFelicidade = nivelFelicidade;
    }

    public int getNivelCansaco() {
        return nivelCansaco;
    }

    public void setNivelCansaco(int nivelCansaco) {
        this.nivelCansaco = nivelCansaco;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }
}