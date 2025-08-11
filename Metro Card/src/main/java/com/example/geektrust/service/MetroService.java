package com.example.geektrust.service;

import com.example.geektrust.constants.Constants;

import java.util.*;
import java.util.stream.Collectors;

public class MetroService {

    Map<String, Integer> cardDetails = new HashMap<>();
    Map<String, Integer> journeyDetails = new HashMap<>();
    Map<String, Integer> charges = new HashMap<>();
    Map<String, Integer> discount = new HashMap<>();
    Map<String, Integer> airportPassengerCount = new HashMap<>();
    Map<String, Integer> centralPassengerCount = new HashMap<>();

    public void balance(String cardNo, int balance) {
        cardDetails.put(cardNo, balance);
        journeyDetails.put(cardNo, 1);
        charges.putIfAbsent(Constants.STATION_CENTRAL, 0);
        charges.putIfAbsent(Constants.STATION_AIRPORT, 0);
        discount.putIfAbsent(Constants.STATION_CENTRAL, 0);
        discount.putIfAbsent(Constants.STATION_AIRPORT, 0);
        airportPassengerCount.putIfAbsent(Constants.PASSENGER_ADULT, 0);
        airportPassengerCount.putIfAbsent(Constants.PASSENGER_KIDS, 0);
        airportPassengerCount.putIfAbsent(Constants.PASSENGER_SENIOR_CITIZEN, 0);
        centralPassengerCount.putIfAbsent(Constants.PASSENGER_ADULT, 0);
        centralPassengerCount.putIfAbsent(Constants.PASSENGER_KIDS, 0);
        centralPassengerCount.putIfAbsent(Constants.PASSENGER_SENIOR_CITIZEN, 0);
    }

    public void checkIn(String cardNo, String passengerType, String station) {
        if (passengerType.equalsIgnoreCase(Constants.PASSENGER_ADULT)) {
            checkInPassengerType(cardNo, Constants.ADULT_CHARGE, station);
            countPassengers(station, Constants.PASSENGER_ADULT);
        } else if (passengerType.equalsIgnoreCase(Constants.PASSENGER_SENIOR_CITIZEN)) {
            checkInPassengerType(cardNo, Constants.SENIOR_CITIZEN_CHARGE, station);
            countPassengers(station, Constants.PASSENGER_SENIOR_CITIZEN);
        } else if (passengerType.equalsIgnoreCase(Constants.PASSENGER_KIDS)) {
            checkInPassengerType(cardNo, Constants.KIDS_CHARGE, station);
            countPassengers(station, Constants.PASSENGER_KIDS);
        }
        journeyDetails.put(cardNo, journeyDetails.get(cardNo) + 1);
    }

    private void countPassengers(String station, String passengerType) {
        if (station.equalsIgnoreCase(Constants.STATION_CENTRAL)) {
            centralPassengerCount.put(passengerType, centralPassengerCount.get(passengerType) + 1);
        } else if (station.equalsIgnoreCase(Constants.STATION_AIRPORT)) {
            airportPassengerCount.put(passengerType, airportPassengerCount.get(passengerType) + 1);
        }
    }

    private void checkInPassengerType(String cardNo, int charge, String station) {
        if (isRoundJourney(cardNo)) {
            double disc = charge * Constants.DISCOUNT;
            charge = (int) disc;
            discount.put(station, (int) (discount.get(station) + disc));
        }
        if (isBalanceAvailable(cardNo, charge)) {
            charges.put(station, charges.get(station) + charge);
        } else {
            double serviceFee = calculateServiceFee(cardNo, charge);
            int reqAmountToBeAdded = charge - cardDetails.get(cardNo);
            cardDetails.put(cardNo, cardDetails.get(cardNo) + reqAmountToBeAdded);
            charges.put(station, (int) (charges.get(station) + charge + serviceFee));
            if (isRoundJourney(cardNo)) {
                charge = charge * Constants.TWO;
            }
        }
        int amount = journeyDetails.get(cardNo) % Constants.TWO == 0 ? (int) (charge * Constants.DISCOUNT) : charge;
        cardDetails.put(cardNo, cardDetails.get(cardNo) - amount);
    }

    public void printSummary() {
        System.out.println("TOTAL_COLLECTION\t" + "CENTRAL\t" + charges.get(Constants.STATION_CENTRAL) + "\t" + discount.get(Constants.STATION_CENTRAL));
        Map<String, Integer> sortedMapCentralPassengers = sortByValue(centralPassengerCount, false);
        System.out.println("PASSENGER_TYPE_SUMMARY");
        sortedMapCentralPassengers.entrySet().forEach(passenger -> {
            if (passenger.getValue() != 0) {
                System.out.println(passenger.getKey() + "\t" + passenger.getValue());
            }
        });
        System.out.println("TOTAL_COLLECTION\t" + "AIRPORT\t" + charges.get(Constants.STATION_AIRPORT) + "\t" + discount.get(Constants.STATION_AIRPORT));
        Map<String, Integer> sortedMapAirportPassengers = sortByValue(airportPassengerCount, false);
        System.out.println("PASSENGER_TYPE_SUMMARY");
        sortedMapAirportPassengers.entrySet().forEach(passenger -> {
            if (passenger.getValue() != 0) {
                System.out.println(passenger.getKey() + "\t" + passenger.getValue());
            }
        });
    }

    private boolean isRoundJourney(String cardNo) {
        return journeyDetails.get(cardNo) % Constants.TWO == 0;
    }

    private double calculateServiceFee(String cardNo, int requiredAmount) {
        double charge = 0;
        int balance = cardDetails.get(cardNo);
        charge = ((requiredAmount - balance) * Constants.SERVICE_FEE);
        return charge;
    }

    private static Map<String, Integer> sortByValue(Map<String, Integer> unsortMap, final boolean order) {
        List<Map.Entry<String, Integer>> list = new LinkedList<>(unsortMap.entrySet());

        // Sorting the list based on values
        list.sort((o1, o2) -> o2.getValue().compareTo(o1.getValue()) == 0
                ? o1.getKey().compareTo(o2.getKey()) //o2.getKey().compareTo(o1.getKey())
                : o2.getValue().compareTo(o1.getValue()));
        return list.stream().collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (a, b) -> b, LinkedHashMap::new));

    }

    private boolean isBalanceAvailable(String cardNo, int requiredAmount) {
        return cardDetails.get(cardNo) >= requiredAmount;
    }

    public Map<String, Integer> getCardDetails() {
        return cardDetails;
    }

    public Map<String, Integer> getCharges() {
        return charges;
    }

    public Map<String, Integer> getDiscount() {
        return discount;
    }
}
