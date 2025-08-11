package com.example.geektrust.controller;

import com.example.geektrust.constants.Constants;
import com.example.geektrust.service.MetroService;

public class MetroController {

    private MetroService metroService = new MetroService();

    public void readInput(String input) {
        String[] inputCommand = input.split(" ");
        if (inputCommand[0].equalsIgnoreCase(Constants.INPUT_BALANCE)) {
            balance(inputCommand);
        } else if (inputCommand[0].equalsIgnoreCase(Constants.INPUT_CHECK_IN)) {
            checkIn(inputCommand);
        } else if (inputCommand[0].equalsIgnoreCase(Constants.INPUT_PRINT_SUMMARY)) {
            summary();
        }
    }

    private void balance(String[] inputCommand) {
        String cardNo = inputCommand[1];
        int balance = Integer.parseInt(inputCommand[2]);
        metroService.balance(cardNo, balance);
    }

    private void checkIn(String[] inputCommand) {
        String cardNo = inputCommand[1];
        String passengerType = inputCommand[2];
        String station = inputCommand[3];
        metroService.checkIn(cardNo, passengerType, station);
    }

    private void summary() {
        metroService.printSummary();
    }
}
