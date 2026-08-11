package br.com.tabelafipe.desafio.Principal;

import br.com.tabelafipe.desafio.Model.DadosBrands;
import br.com.tabelafipe.desafio.Model.DadosCarro;
import br.com.tabelafipe.desafio.Model.DadosModeloAno;
import br.com.tabelafipe.desafio.Model.DadosModelos;
import br.com.tabelafipe.desafio.Services.ConsumirApi;
import br.com.tabelafipe.desafio.Services.ConverteDados;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Principal {
    private Scanner leitor=new Scanner(System.in);
    private ConsumirApi consumirApi=new ConsumirApi();
    private ConverteDados converteDados=new ConverteDados();
    private final String ENDERECO="https://fipe.parallelum.com.br/api/v2/";


    public void exibirMenu(){
        System.out.println("=======OPÇÕES=======");
        System.out.println(" cars \n motorcycles \n trucks");
        System.out.println("\ndigite o código do veiculo:");
        String veiculo=leitor.nextLine();
        String json=consumirApi.obterDados(ENDERECO+veiculo.toLowerCase()+"/brands");
        List<DadosBrands>listaBrands=converteDados.obterLista(json,DadosBrands.class);
        listaBrands.forEach(e-> System.out.println("código: "+e.codigo()+" marca: "+e.marcas()));
        System.out.println("digite o codigo da marca:");
        String idMarca=leitor.nextLine();
        json=consumirApi.obterDados(ENDERECO+veiculo.toLowerCase()+"/brands/"+idMarca+"/models");
        List<DadosModelos>listaModelos=converteDados.obterLista(json, DadosModelos.class);
        listaModelos.forEach(e-> System.out.println("código: "+e.codigo()+" nome: "+e.nome()));
        System.out.println("Digite um trecho do nome do veiculo para busca:");
        String trecho=leitor.nextLine();
        List<DadosModelos>listaTrecho=listaModelos.stream()
                .filter(e->e.nome().toUpperCase().contains(trecho.toUpperCase()))
                .collect(Collectors.toList());

        listaTrecho.forEach(e-> System.out.println("código: "+e.codigo()+" nome: "+ e.nome()));

        System.out.println("digite o codigo do modelo para consultar o valor por ano:");
        String codigo=leitor.nextLine();
        json=consumirApi.obterDados(ENDERECO+veiculo.toLowerCase()+"/brands/"+idMarca+"/models/"+codigo+"/years");
        List<DadosModeloAno>modeloPorAno=converteDados.obterLista(json, DadosModeloAno.class);
        List<String>listaAnos=modeloPorAno.stream()
                .map(e->e.codigo())
                .collect(Collectors.toList());
        DadosCarro carro=null;
        List<DadosCarro>listaDeCarros=new ArrayList<>();
        for(int i=0;i<modeloPorAno.size();i++){
            json=consumirApi.obterDados(ENDERECO+veiculo.toLowerCase()+"/brands/"+idMarca+"/models/"+codigo+"/years/"+listaAnos.get(i));
            carro=converteDados.desserializar(json,DadosCarro.class);
            listaDeCarros.add(carro);
        }
        listaDeCarros.forEach(System.out::println);



    }
}
