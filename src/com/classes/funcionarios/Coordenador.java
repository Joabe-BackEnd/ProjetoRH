package com.classes.funcionarios;

public class Coordenador extends FuncionarioComRegistro{

    public Coordenador(int id, String nome) {
        super(id, nome);
    }

    public String toString() {
        String s = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("Coordenador" + "\n");
        sb.append(s);
        return sb.toString();
    }
}
