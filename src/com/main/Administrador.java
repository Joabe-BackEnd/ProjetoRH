package com.main;

import com.classes.exceptions.IdInvalido;
import com.classes.exceptions.OpcaoInvalida;
import com.classes.funcionarios.Funcionario;

import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.Set;

public class Administrador {

    static void main(String[] args) {
        ListaDeFuncionarios listaDeFuncionarios = new ListaDeFuncionarios();
        Scanner scan = new Scanner(System.in);

        int id = 0;
        int opcoesMenu;
        System.out.println("Boas-vindas administrador!");
        do {
            System.out.println("Digite");
            System.out.println("1: para listar funcionários.");
            System.out.println("2: para listar registro de horas de um funcionário.");
            System.out.println("3: para modificar registro de horas de um funcionário.");
            System.out.println("4: para adicionar horas extras.");
            System.out.println("5: para sair do programa.");

            opcoesMenu = retornarOpcao(scan);
            switch (opcoesMenu){
                case 1:
                    listaDeFuncionarios.listarFuncionarios();
                    // listar funcionários
                    break;
                case 2:
                    id = listaDeFuncionarios.buscarFuncionario(scan);
                    listaDeFuncionarios.listarRegistroDeHoras(id);
                    // listar registro de horas de um funcionário
                    break;
                case 3:
                    id = listaDeFuncionarios.buscarFuncionario(scan);
                    scan.nextLine();
                    listaDeFuncionarios.modificarRegistroDeHoras(scan,id);
                    //modificar registro de horas de um funcionário
                    break;
                case 4:
                    id = listaDeFuncionarios.buscarFuncionario(scan);
                    listaDeFuncionarios.adicionarHorasExtras(scan, id);
                    //para adicionar horas extras
                    break;
                case 5:
                    System.out.println("Obrigado por usar nosso sistema!");
                    //para sair do programa
                    break;
            }
        }while (opcoesMenu != 5);
    }

    private static int retornarOpcao(Scanner scan){
        int opcao = 0;
        boolean continuar = true;
        do {
            continuar = false;
            try{
                opcao = scan.nextInt();
                invalidarOpcao(opcao);
            }catch (OpcaoInvalida e){
                System.out.println(e.getMessage());
                System.out.println("Tente novamente:");
                continuar = true;
            }catch (InputMismatchException e){
                System.out.println("Erro: entre com números válidos");
                System.out.println("Tente novamente:");
                scan.nextLine();
                continuar = true;
            }
        }while (continuar);
        return opcao;
    }

    private static void invalidarOpcao(int opcao){
        if (opcao < 1 || opcao > 5){
            throw new OpcaoInvalida("Erro: escolha uma opção entre 1 e 5");
        }
    }

}
