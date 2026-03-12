public class Main {
    public static void main(String[] args) {

        // Pessoa e amigo
        Pessoa p1 = new Pessoa();
        p1.nome = "Joao";

        Pessoa p2 = new Pessoa();
        p2.nome = "Carlos";

        p1.amigo = p2;

        System.out.println(p1.nome + " é amigo de " + p1.amigo.nome);


        // Estudante, disciplina e professor
        Professor prof = new Professor();
        prof.nome = "Marcos";

        Disciplina disc = new Disciplina();
        disc.nome = "Programacao";
        disc.professor = prof;

        Estudante aluno = new Estudante();
        aluno.nome = "Ana";
        aluno.disciplina = disc;

        System.out.println(aluno.nome + " estuda " + aluno.disciplina.nome +
                " com o professor " + aluno.disciplina.professor.nome);


        // Empresa e funcionários
        Funcionario f1 = new Funcionario();
        f1.nome = "Pedro";

        Funcionario f2 = new Funcionario();
        f2.nome = "Lucas";

        Empresa emp = new Empresa();
        emp.nome = "Empresa X";
        emp.funcionarios = new Funcionario[]{f1, f2};

        System.out.println("Funcionarios da " + emp.nome + ":");
        System.out.println(emp.funcionarios[0].nome);
        System.out.println(emp.funcionarios[1].nome);


        // Conta bancária e cliente
        Cliente c = new Cliente();
        c.nome = "Maria";

        ContaBancaria conta = new ContaBancaria();
        conta.numero = 123;
        conta.cliente = c;

        System.out.println("Conta " + conta.numero + " pertence a " + conta.cliente.nome);
    }
}