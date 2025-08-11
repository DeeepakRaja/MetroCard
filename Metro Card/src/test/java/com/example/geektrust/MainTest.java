package com.example.geektrust;

import com.example.geektrust.controller.MetroController;
import com.example.geektrust.service.MetroService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.FileNotFoundException;

public class MainTest {

    MetroService metroService = new MetroService();

    @Test
    public void testBalance() {
        metroService.balance("MC1", 500);
        Assertions.assertEquals(500, metroService.getCardDetails().get("MC1"));
    }

    @Test
    public void testCheckInAdultNoBalance() {
        metroService.balance("MC1", 100);
        metroService.checkIn("MC1", "ADULT", "CENTRAL");
        Assertions.assertEquals(202, metroService.getCharges().get("CENTRAL"));
    }

    @Test
    public void testCheckInAdultNoBalanceReturnJourney() {
        metroService.balance("MC1", 200);
        metroService.checkIn("MC1", "ADULT", "CENTRAL");
        metroService.checkIn("MC1", "ADULT", "AIRPORT");
        Assertions.assertEquals(200, metroService.getCharges().get("CENTRAL"));
        Assertions.assertEquals(102, metroService.getCharges().get("AIRPORT"));
        Assertions.assertEquals(100, metroService.getDiscount().get("AIRPORT"));
    }

    @Test
    public void testCheckInAdultReturnJourney() {
        metroService.balance("MC1", 500);
        metroService.checkIn("MC1", "ADULT", "CENTRAL");
        metroService.checkIn("MC1", "ADULT", "AIRPORT");
        Assertions.assertEquals(200, metroService.getCharges().get("CENTRAL"));
        Assertions.assertEquals(100, metroService.getCharges().get("AIRPORT"));
        Assertions.assertEquals(100, metroService.getDiscount().get("AIRPORT"));
    }

    @Test
    public void testCheckInAdultCentral() {
        metroService.balance("MC1", 500);
        metroService.checkIn("MC1", "ADULT", "CENTRAL");
        Assertions.assertEquals(200, metroService.getCharges().get("CENTRAL"));
    }

    @Test
    public void testCheckInSeniorCitizenCentral() {
        metroService.balance("MC1", 500);
        metroService.checkIn("MC1", "SENIOR_CITIZEN", "CENTRAL");
        Assertions.assertEquals(100, metroService.getCharges().get("CENTRAL"));
    }

    @Test
    public void testCheckInKidCentral() {
        metroService.balance("MC1", 500);
        metroService.checkIn("MC1", "KID", "CENTRAL");
        Assertions.assertEquals(50, metroService.getCharges().get("CENTRAL"));
    }

    @Test
    public void testCheckInAdultAirport() {
        metroService.balance("MC1", 500);
        metroService.checkIn("MC1", "ADULT", "AIRPORT");
        Assertions.assertEquals(200, metroService.getCharges().get("AIRPORT"));
    }

    @Test
    public void testCheckInSeniorCitizenAirport() {
        metroService.balance("MC1", 500);
        metroService.checkIn("MC1", "SENIOR_CITIZEN", "AIRPORT");
        Assertions.assertEquals(100, metroService.getCharges().get("AIRPORT"));
    }

    @Test
    public void testCheckInKidAirport() {
        metroService.balance("MC1", 500);
        metroService.checkIn("MC1", "KID", "AIRPORT");
        Assertions.assertEquals(50, metroService.getCharges().get("AIRPORT"));
    }

    @Test
    public void testPrintSummary() {
        metroService.balance("MC1", 400);
        metroService.balance("MC2", 100);
        metroService.balance("MC3", 50);
        metroService.balance("MC4", 50);
        metroService.checkIn("MC1", "SENIOR_CITIZEN", "AIRPORT");
        metroService.checkIn("MC2", "KID", "AIRPORT");
        metroService.checkIn("MC3", "ADULT", "CENTRAL");
        metroService.checkIn("MC1", "SENIOR_CITIZEN", "CENTRAL");
        metroService.checkIn("MC3", "ADULT", "AIRPORT");
        metroService.checkIn("MC3", "ADULT", "CENTRAL");
        metroService.printSummary();
    }

//    Main main = new Main();
//
//    @Test
//    public void testMain() throws FileNotFoundException {
//        main.run("C:\\Users\\deepak.raja\\OneDrive - SintecMedia Ltd\\Documents\\Geek Trust\\Metro Card\\Metro Card\\sample_input\\input1.txt");
//    }
//
//    @Test
//    public void testMain1() throws FileNotFoundException {
//        main.run("C:\\Users\\deepak.raja\\OneDrive - SintecMedia Ltd\\Documents\\Geek Trust\\Metro Card\\Metro Card\\sample_input\\input2.txt");
//    }
}