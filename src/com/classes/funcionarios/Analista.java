package com.classes.funcionarios;

public class Analista extends FuncionarioComRegistro{

    public Analista(int id, String nome) {
        super(id, nome);
    }

    public String toString() {
        String s = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("Analista" + "\n");
        sb.append(s);
        return sb.toString();
    }
}
