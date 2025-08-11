package com.example.geektrust;

import com.example.geektrust.controller.MetroController;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

public class Main {

    MetroController metroController = new MetroController();

    public static void main(String[] args) throws FileNotFoundException {
        Main main = new Main();
        main.run(args[0]);
    }

    public void run(String path) throws FileNotFoundException {
        FileInputStream fis = new FileInputStream(path);
        Scanner sc = new Scanner(fis);
        while (sc.hasNextLine()) {
            metroController.readInput(sc.nextLine());
        }
        sc.close();
    }
}