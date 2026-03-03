package com.java;

import com.java.configuration.persistence.DatabaseInitializer;
import com.java.view.MenuView;

public class Main {
    public static void main(String[] args) {
        // Inicializa o banco de dados (criação das tabelas)
        DatabaseInitializer.initializeDatabase();
        new MenuView().exibirMenu();

    }
}