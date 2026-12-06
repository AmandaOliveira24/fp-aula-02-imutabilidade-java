/**
 * Classe para você testar suas implementações.
 * Veja o README para mais detalhes.
 */
public class Principal {
    public static void main(final String[] args) {
        // Testando CidadeRecord (imutável)
        CidadeRecord cidadeRecord = new CidadeRecord("Palmas");

        System.out.println("Cidade Record: " + cidadeRecord.nome());


        // Testando Cidade (mutável)
        Cidade cidade = new Cidade("Palmas");

        System.out.println("Cidade original: " + cidade.getNome());

        cidade.setNome("Araguaína");

        System.out.println("Cidade alterada: " + cidade.getNome());


        // Testando PessoaRecordShallow
        PessoaRecordShallow pessoaShallow =
                new PessoaRecordShallow("Amanda", cidade);

        System.out.println("Pessoa Shallow: " + pessoaShallow.nome());
        System.out.println("Cidade da pessoa: " + pessoaShallow.cidade().getNome());

        cidade.setNome("Gurupi");

        System.out.println("Cidade após alteração: " +
                pessoaShallow.cidade().getNome());


        // Testando PessoaRecord (imutabilidade profunda)
        CidadeRecord cidadeImutavel = new CidadeRecord("Palmas");

        PessoaRecord pessoa = new PessoaRecord("Amanda", cidadeImutavel);

        System.out.println("Pessoa Record: " + pessoa.nome());
        System.out.println("Cidade imutável: " + pessoa.cidade().nome());



    }
}
