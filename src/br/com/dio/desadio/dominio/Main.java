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


        System.out.println(curso);
        System.out.println(curso2);
        System.out.println(mentoria);

    }
}
