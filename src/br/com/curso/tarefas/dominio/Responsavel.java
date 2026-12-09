package dominio;

/* Antes
public class Responsavel {
    String matricula;
    String nome;
    boolean ativo;    

*/

public class Responsavel {
    private String matricula;
    private String nome;
    private boolean ativo;    


/* cadastrar	matrícula e nome	void (vazio)	preencher os dados iniciais e ativar o responsável */
public void cadastrar(String matricula, String nome) {
    this.matricula = matricula;
    this.nome = nome;
    this.ativo = true;
}

/* obterMatricula	nenhum	String	devolver a matrícula */
public String obterMatricula() {
    return matricula;
}

/* obterNome	nenhum	String	devolver o nome */
public String obterNome() {
    return nome;
}

/* estaAtivo	nenhum	boolean	informar se o responsável está ativo */
public boolean estaAtivo() {
    return ativo;
}

/* ativar	nenhum	void	alterar a situação para ativa */
public void ativar() {
    ativo = true;
}

/* desativar	nenhum	void	alterar a situação para inativa */
public void desativar() {
    ativo = false;
}
}