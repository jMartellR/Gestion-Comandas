package com.example;

import java.util.HashMap;

public class Comanda {

    private static HashMap<String, String> var = new HashMap<>();

    public static HashMap<String, String> getVar() {
        return var;
    }

    public static void setVar(String clave, String valor) {
        var.put(clave, valor);
    }

}
