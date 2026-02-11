package com.classes.funcionarios;

public class Estagiario extends Funcionario{
    public Estagiario(int id, String nome) {
        super(id, nome);
    }

    public String toString() {
        String s = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("Estagiário" + "\n");
        sb.append(s);
        return sb.toString();
    }

}
