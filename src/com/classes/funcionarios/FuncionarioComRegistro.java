package com.classes.funcionarios;

import com.classes.exceptions.DataInvalida;
import com.classes.registrodehoras.RegistroDeHoras;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;

public abstract class FuncionarioComRegistro extends Funcionario{
    private Set<RegistroDeHoras> registroDeHoras;

    public FuncionarioComRegistro(int id, String nome) {
        super(id, nome);
        this.registroDeHoras = new TreeSet<>(Comparator.comparing(RegistroDeHoras::getDia));
    }

    public void imprimirRegistro(){
        StringBuilder s = new StringBuilder();
        for (RegistroDeHoras registro: this.registroDeHoras){
            s.append(registro);
        }
        if (s.toString().isEmpty()){
            System.out.println("Não há lista de resgistros relacionadas a esse funcionário.");
        }else {
            System.out.println(s.toString());
        }
    }

    public void setRegistroDeHoras(LocalDate dia, LocalTime horaEntrada, LocalTime horaSaida){
        this.registroDeHoras.add(new RegistroDeHoras(dia, horaEntrada, horaSaida));
    }

    public void invalidarDataIgual(LocalDate date){
        for (RegistroDeHoras r: this.registroDeHoras){
            if (r.getDia().isEqual(date)){
                throw new DataInvalida("Erro: não é permitido modificar uma data ja registrada.");
            }
        }
    }

    public boolean dataJaRegistrada(LocalDate date){
        for (RegistroDeHoras r: this.registroDeHoras){
            if(r.getDia().isEqual(date)){
                return true;
            }
        }
        return false;
    }

    public void setHoraExtra(LocalDate date, LocalTime horaExtra){
        for (RegistroDeHoras r: this.registroDeHoras){
            if(r.getDia().isEqual(date)){
                r.setHoraSaida(r.getHoraSaida().plusHours(horaExtra.getHour()));
                r.setHoraSaida(r.getHoraSaida().plusMinutes(horaExtra.getMinute()));
            }
        }
    }
}
