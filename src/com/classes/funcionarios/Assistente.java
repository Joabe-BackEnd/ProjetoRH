package com.classes.funcionarios;

public class Assistente extends FuncionarioComRegistro{

    public Assistente(int id, String nome) {
        super(id, nome);
    }

    public String toString() {
        String s = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("Assistente" + "\n");
        sb.append(s);
        return sb.toString();
    }
}
