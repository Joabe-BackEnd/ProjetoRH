package com.classes.funcionarios;

public class Gerente extends FuncionarioComRegistro{

    public Gerente(int id, String nome) {
        super(id, nome);
    }

    public String toString() {
        String s = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("Gerente" + "\n");
        sb.append(s);
        return sb.toString();
    }
}
