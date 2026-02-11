package com.main;

import com.classes.exceptions.DataInvalida;
import com.classes.exceptions.HorarioInvalido;
import com.classes.exceptions.IdInvalido;
import com.classes.funcionarios.*;
import com.classes.registrodehoras.RegistroDeHoras;

import javax.xml.crypto.Data;
import java.io.ObjectInputFilter;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;

public class ListaDeFuncionarios implements Iterable<Funcionario>{
    private Set<Funcionario> listaDeFuncionarios;

    public ListaDeFuncionarios(){
        this.listaDeFuncionarios = new TreeSet<>(
                (f1, f2) -> Integer.compare(f1.getId(), f2.getId())
        );
        this.listaDeFuncionarios.add(new Gerente(1, "Joabe"));
        this.listaDeFuncionarios.add(new Coordenador(2, "Professor-Ebac"));
        this.listaDeFuncionarios.add(new Coordenador(3, "Cauã"));
        this.listaDeFuncionarios.add(new Analista(4, "Mel"));
        this.listaDeFuncionarios.add(new Analista(5, "Lucas"));
        this.listaDeFuncionarios.add(new Assistente(6, "Raquel"));
        this.listaDeFuncionarios.add(new Coordenador(7, "Aurea"));
        this.listaDeFuncionarios.add(new Assistente(8, "Joaldo"));
        this.listaDeFuncionarios.add(new Estagiario(9, "Alan"));
        this.listaDeFuncionarios.add(new Estagiario(10, "George"));
    }

    public void listarFuncionarios(){
        for (Funcionario f: this.listaDeFuncionarios){
            System.out.println(f);
            System.out.println("-----------------------------");
        }
    }

    public void listarRegistroDeHoras(int id){
        for (Funcionario f: this.listaDeFuncionarios){
            if (f.getId() == id && f instanceof FuncionarioComRegistro){
                ((FuncionarioComRegistro) f).imprimirRegistro();
            } else if (f.getId() == id && f instanceof Estagiario) {
                System.out.println("Estagiários não possuem horas de registro!");
            }
        }
    }

    public void modificarRegistroDeHoras(Scanner scan,int id){
        for (Funcionario f: this.listaDeFuncionarios){
            if (f.getId() == id && f instanceof FuncionarioComRegistro){
                validacoesParaRegistrarDataEHora(scan, (FuncionarioComRegistro) f);
            } else if (f.getId() == id && f instanceof Estagiario) {
                System.out.println("Estagiários não possuem registro de horas.");
                break;
            }
        }
    }

    public void adicionarHorasExtras(Scanner scan,int id){
        for (Funcionario f: this.listaDeFuncionarios){
            if (f.getId() == id && (f instanceof Assistente || f instanceof Analista || f instanceof Coordenador)){
                validacoesParaHoraExtra((FuncionarioComRegistro) f,scan);
            } else if (f.getId() == id && f instanceof Gerente) {
                System.out.println("Gerentes não possuem horas extras");
            } else if (f.getId() == id && f instanceof Estagiario) {
                System.out.println("Estagiários não possuem horas extras");
            }
        }
    }

    private void validacoesParaHoraExtra(FuncionarioComRegistro f,Scanner scan){
        LocalDate data = retornarDataRegistrada(f, scan);
        if (data == null){
            System.out.println("Data inserida não registrada, tente novamente mais tarde");
        }else {
            LocalTime horaParaAdicionar = retornarHoraExtra(f,scan);
            if (horaParaAdicionar != null){
                f.setHoraExtra(data,horaParaAdicionar);
            }
        }
    }

    private LocalDate retornarDataRegistrada(FuncionarioComRegistro f,Scanner scan){
        boolean temExcessao = true;
        DateTimeFormatter formatterData = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate data = null;
        scan.nextLine();

        System.out.println("Entre com a data das horas extras");
        do {
            temExcessao = false;
            String dataDasHorasExtras = scan.nextLine();
            try{
                data = LocalDate.parse(dataDasHorasExtras, formatterData);
            }catch (DateTimeParseException e){
                temExcessao = true;
                System.out.println("Erro: entre com uma data válida");
            }catch (MissingFormatArgumentException e){
                temExcessao = true;
                System.out.println("Erro: entre com uma data válida");
            }
        }while (temExcessao);
        if(f.dataJaRegistrada(data)){
            return data;
        }
        return null;
    }

    private LocalTime retornarHoraExtra(FuncionarioComRegistro f,Scanner scan){
        boolean temExcessao = true;
        DateTimeFormatter formatterHora = DateTimeFormatter.ofPattern("HH:mm");
        LocalTime horaARetornar = null;
        if (f instanceof Analista || f instanceof Assistente){
            System.out.println("Insira o valor das horas extras para somar ao registro(padrão HH:mm)");
            do {
                temExcessao = false;
                String hora = scan.nextLine();
                try{
                    horaARetornar = LocalTime.parse(hora,formatterHora);
                    invalidarHoraExtra(f,horaARetornar);
                }catch (HorarioInvalido e){
                    System.out.println(e.getMessage());
                    temExcessao = true;
                }catch (DateTimeParseException e){
                    System.out.println("Erro: entre com um horario válido");
                    temExcessao = true;
                }
            }while (temExcessao);
            return horaARetornar;
        } else if (f instanceof Coordenador) {
            System.out.println("Insira o valor das horas extras para somar ao registro(padrão HH:mm)");
            do {
                temExcessao = false;
                String hora = scan.nextLine();
                try{
                    horaARetornar = LocalTime.parse(hora,formatterHora);
                    invalidarHoraExtra(f,horaARetornar);
                }catch (HorarioInvalido e){
                    System.out.println(e.getMessage());
                    temExcessao = true;
                }catch (DateTimeParseException e){
                    System.out.println("Erro: entre com um horario válido");
                    temExcessao = true;
                }
            }while (temExcessao);
            return horaARetornar;
        }
        return null;
    }

    private void validacoesParaRegistrarDataEHora(Scanner scan, FuncionarioComRegistro f){
        boolean temExcessao = false;
        DateTimeFormatter formatterData = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DateTimeFormatter formatterHora = DateTimeFormatter.ofPattern("HH:mm");
        LocalDate dataDoRegistro = null;
        LocalTime horaDeEntrada = null;
        LocalTime horaDeSaida = LocalTime.of(6,1);
        //String horaDeSaidaPadrao = "22:00";
        //LocalTime horaDeSaida = LocalTime.parse(horaDeSaidaPadrao,formatterHora);

        System.out.println("Insira a data do registro(dd/MM/yyyy)");
        do{
            temExcessao = false;
            String diaDoRegistro = scan.nextLine();
            try{
                dataDoRegistro = LocalDate.parse(diaDoRegistro,formatterData);
                invalidarData(dataDoRegistro, f);
            }catch (DateTimeParseException e){
                temExcessao = true;
                System.out.println("Erro: entre com uma data válida");
            }catch (MissingFormatArgumentException e){
                temExcessao = true;
                System.out.println("Erro: entre com uma data válida");
            }catch (DataInvalida e){
                temExcessao = true;
                System.out.println(e.getMessage());
            }
        }while (temExcessao);
        System.out.println("Data registrada.");

        System.out.println("Insira o horário de entrada do registro(HH:mm)");
        do {
            temExcessao = false;
            String hora = scan.nextLine();
            try{
                horaDeEntrada = LocalTime.parse(hora,formatterHora);
                invalidarHorario(horaDeEntrada,horaDeSaida);
            }catch (DateTimeParseException e){
                System.out.println("Erro: entre com um horario válido");
                temExcessao = true;
            }catch (HorarioInvalido e){
                System.out.println(e.getMessage());
                temExcessao = true;
            }
        }while (temExcessao);
        System.out.println("Horario de entrada registrado.");

        System.out.println("Insira o horário de saída do registro(HH:mm)");
        do {
            temExcessao = false;
            String hora = scan.nextLine();
            try{
                horaDeSaida = LocalTime.parse(hora,formatterHora);
                invalidarHorario(horaDeEntrada,horaDeSaida);
            }catch (DateTimeParseException e){
                System.out.println("Erro: entre com um horario válido");
                temExcessao = true;
            }catch (HorarioInvalido e){
                temExcessao = true;
                System.out.println(e.getMessage());
            }
        }while (temExcessao);
        System.out.println("Horario de saída registrado.");

        f.setRegistroDeHoras(dataDoRegistro,horaDeEntrada,horaDeSaida);
    }

    private void invalidarData(LocalDate date, FuncionarioComRegistro f){
        f.invalidarDataIgual(date);
    }

    private void invalidarHorario(LocalTime horaDeEntrada,LocalTime horaDeSaida){
        LocalTime horarioMinimoDeEntrada = LocalTime.of(6, 0);
        LocalTime horarioMaximoDeSaida = LocalTime.of(22, 0);
        LocalTime horasTrabalhadas = horaDeEntrada.plusHours(8);
        if (horaDeEntrada.isAfter(horaDeSaida)){
            throw new HorarioInvalido("Erro: horario de saída deve ser depois do horário de entrada.");
        }else if (horaDeEntrada.isBefore(horarioMinimoDeEntrada)){
            throw new HorarioInvalido("Erro: horario de entrada não pode ser anterior a 6:00 horas");
        } else if (horaDeSaida.isAfter(horarioMaximoDeSaida)) {
            throw new HorarioInvalido("Erro: horario de saída não pode ser posterior a 22:00 horas");
        } else if (horaDeSaida.isAfter(horasTrabalhadas)){
            throw new HorarioInvalido("Erro: a partir de 8 horas de trabalho, o funcionário recebe extra");
        }
    }

    private void invalidarHoraExtra(FuncionarioComRegistro f,LocalTime hora){
        LocalTime analistaEAssistente = LocalTime.of(3,0);
        LocalTime coordenador = LocalTime.of(5,0);
        if (f instanceof Assistente || f instanceof Analista){
            if (hora.isAfter(analistaEAssistente)){
                throw new HorarioInvalido("Erro: assistentes ou analistas possuem no máximo 3 horas extras");
            }
        } else if (f instanceof Coordenador) {
            if (hora.isAfter(coordenador)){
                throw new HorarioInvalido("Erro: coordenadores possuem no máximo 5 horas extras");
            }
        }
    }

    public Iterator<Funcionario> iterator() {
        return listaDeFuncionarios.iterator();
    }

    public int buscarFuncionario(Scanner scan){
        int id = 0;
        System.out.print("Entre com o id do funcionário: ");
        do {
            try {
                id = scan.nextInt();
                invalidarID(id);
            }catch (IdInvalido e){
                System.out.println(e.getMessage());
                System.out.println("Entre com um ID válido:");
            }catch (InputMismatchException e){
                System.out.println("Erro: somente números podem ser ID's");
                System.out.println("Entre com um ID válido:");
                scan.nextLine();
            }
        }while (id <= 0);

        for (Funcionario f: this.listaDeFuncionarios){
            if (f.getId() == id){
                return id;
            }
        }
        return -1;
    }

    private void invalidarID(int id){
        if (id < 1){
            throw new IdInvalido("Erro: os ID's dos funcionários não podem ser menores que 1");
        }
    }
}
