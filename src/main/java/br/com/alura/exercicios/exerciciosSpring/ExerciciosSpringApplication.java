package br.com.alura.exercicios.exerciciosSpring;

import br.com.alura.exercicios.exerciciosSpring.exercicioparte6.Assinatura;
import br.com.alura.exercicios.exerciciosSpring.exercicioparte6.Produto;
import br.com.alura.exercicios.exerciciosSpring.exercicioparte6.Servico;
import br.com.alura.exercicios.exerciciosSpring.exercicioparte6.avaliacao.Avaliacao;
import br.com.alura.exercicios.exerciciosSpring.service.ConverterDados;
import br.com.alura.exercicios.exerciciosSpring.service.EscreverDados;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ExerciciosSpringApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(ExerciciosSpringApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
//		Contador cont = new Contador();
//		cont.contador(6,20);

		Tarefa tarefa = new Tarefa();
		tarefa.setDescricao("Remedio para gases");
		tarefa.setPessoaResponsavel("Meu Amigo");
		tarefa.setConcluida(true);

		EscreverDados escreve = new EscreverDados();
		escreve.escreverDadados("tarefa2.json", tarefa);

		ConverterDados converte = new ConverterDados();

		Tarefa tarefaPronta = converte.obterDado("tarefa2.json", Tarefa.class);
		System.out.println(tarefaPronta);


		Produto celular = new Produto("Iphone");

		Avaliacao<Produto> notaP = new Avaliacao<>(celular, 10,"Muito bom");
		System.out.println(notaP);
		Servico limpeza = new Servico("Limpeza");
		Avaliacao<Servico> notaS = new Avaliacao<>(limpeza, 9, "Faltou a cozinha");
		System.out.println(notaS);
	}
}
