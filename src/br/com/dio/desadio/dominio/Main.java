package br.com.dio.desadio.dominio;

import java.time.LocalDate;

public class Main {

    public static void main(String[] args){
        Curso curso = new Curso();
        curso.setTitulo("Java");
        curso.setDescricao("descrição curso java");
        curso.setCargaHoraria(7);

        Curso curso2 = new Curso();
        curso2.setTitulo("Javascript");
        curso2.setDescricao("descrição curso javascript");
        curso2.setCargaHoraria(8);

        Mentoria mentoria = new Mentoria();
        mentoria.setTitulo("Mentoria Java");
        mentoria.setDescricao("descrição mentoria Java");
        mentoria.setData(LocalDate.now());

        Bootcamp bootcamp = new Bootcamp();
        bootcamp.setNome("Bootcamp Java Developer");
        bootcamp.setDescricao("descrição do bootcamp Java Developer");
        bootcamp.getConteudos().add(curso);
        bootcamp.getConteudos().add(curso2);
        bootcamp.getConteudos().add(mentoria);

        Dev devCoutinho = new Dev();
        devCoutinho.setNome("Reginaldo Coutinho");
        devCoutinho.inscreverBootcamp(bootcamp);
        devCoutinho.progredir();

        Dev devJoao = new Dev();
        devJoao.setNome("João");
        devJoao.inscreverBootcamp(bootcamp);
        devJoao.progredir();
        devJoao.progredir();
        devJoao.progredir();

        System.out.println("Conteudos Inscritos Coutinho: " + devCoutinho.getConteudosInscritos());
        System.out.println("Conteudos Concluídos Coutinho: " + devCoutinho.getConteudosConcluidos());
        System.out.println("XP: " + devCoutinho.calcularXp());
        System.out.println("Conteudos Inscritos João: " + devJoao.getConteudosInscritos());
        System.out.println("Conteudos Concluídos João: " + devJoao.getConteudosConcluidos());
        System.out.println("XP: " + devJoao.calcularXp());
    }
}
