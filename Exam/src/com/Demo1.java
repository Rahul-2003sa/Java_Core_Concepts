package com;

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;

class Tap {
    LocalDateTime timestamp;
    String line;
    String station;
    double charged;
    Tap(String datetime, String line, double charged, String station) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        this.timestamp = LocalDateTime.parse("2025-" + datetime, formatter);
        this.line = line;
        this.station = station;
        this.charged = charged;
    }
}
interface FareRule {
    double apply(Tap tap, List<Tap> history);
}
class BaseFareRules implements FareRule {
    public double apply(Tap tap, List<Tap> history) {
        return 25.0;
    }
}
class PeakFareRule implements FareRule {
    public double apply(Tap tap, List<Tap> history) {
        int hour = tap.timestamp.getHour();
        if ((hour >= 8 && hour < 10) || (hour >= 18 && hour < 20)) {
            return 37.5;
        }
        return -1;
    }
}
class TransferRule implements FareRule {
    public double apply(Tap tap, List<Tap> history) {
        for (int i = history.size() - 1; i >= 0; i--) {
            Tap prev = history.get(i);
            Duration diff = Duration.between(prev.timestamp, tap.timestamp);
            if (diff.toMinutes() <= 30 && prev.charged > 0) {
                return 0.0;
            }
        }
        return -1;
    }
}

class NightDiscountRule implements FareRule {
    public double apply(Tap tap, List<Tap> history) {
        int hour = tap.timestamp.getHour();
        if (hour >= 22 && hour < 24) {
            return 20.0;
        }
        return -1;
    }
}
class PostMidnightRule implements FareRule {
    public double apply(Tap tap, List<Tap> history) {
        int hour = tap.timestamp.getHour();
        if (hour >= 0 && hour < 4) {
            return 16.25;
        }
        return -1;
    }
}
class FareConfig {
    boolean baseFare = true;
    boolean peakFare = true;
    boolean transfer = true;
    boolean nightDiscount = true;
    boolean postMidnight = true;
}
class TariffEngine {
    FareConfig config;
    List<FareRule> rules = new ArrayList<>();
    TariffEngine(FareConfig config) {
        this.config = config;
        if (config.transfer) rules.add(new TransferRule());
        if (config.peakFare) rules.add(new PeakFareRule());
        if (config.nightDiscount) rules.add(new NightDiscountRule());
        if (config.postMidnight) rules.add(new PostMidnightRule());
        if (config.baseFare) rules.add(new BaseFareRules());
    }
    double computeFare(Tap tap, List<Tap> history) {
        for (FareRule rule : rules) {
            double fare = rule.apply(tap, history);
            if (fare >= 0) return fare;
        }
        return 25.0; 
    }
}
public class Demo1 {
    public static void main(String[] args) {
        List<Tap> tapLog = Arrays.asList(
            new Tap("07-01 07:20", "G", 25, "BD"),
            new Tap("07-01 08:01", "G", 37.5, "NC"),
            new Tap("07-01 08:30", "R", 0, "YH"),
            new Tap("07-01 08:32", "Y", 37.5, "YH"),
            new Tap("07-01 10:01", "R", 25, "KL"),
            new Tap("07-01 10:28", "Y", 0, "NC"),
            new Tap("07-01 10:32", "Y", 25, "JT"),
            new Tap("07-01 14:36", "G", 25, "NC"),
            new Tap("07-01 22:15", "Y", 20, "BD"),
            new Tap("07-01 23:58", "G", 20, "NC"),
            new Tap("07-02 00:45", "X", 16.25, "NC"),
            new Tap("07-02 01:10", "G", 0, "BD"),
            new Tap("07-02 04:01", "G", 25, "BD"),
            new Tap("07-02 13:05", "Y", 25, "JT"),
            new Tap("07-02 13:15", "G", 0, "KL"),
            new Tap("07-02 13:36", "G", 25, "JT"),
            new Tap("07-02 18:02", "Y", 37.5, "BD"),
            new Tap("07-02 18:18", "Y", 0, "NC"),
            new Tap("07-02 20:01", "G", 25, "KL"),
            new Tap("07-02 20:15", "R", 0, "YT"),
            new Tap("07-02 22:02", "Y", 20, "KL"),
            new Tap("07-02 23:15", "G", 20, "BD"),
            new Tap("07-03 00:20", "R", 16.25, "NC")
        );
        FareConfig config = new FareConfig(); 
        TariffEngine engine = new TariffEngine(config);
        List<Tap> history = new ArrayList<>();
        for (Tap tap : tapLog) {
            double computed = engine.computeFare(tap, history);
            System.out.printf("Tap at %s → Expected: ₹%.2f, Computed: ₹%.2f\n",
                tap.timestamp, tap.charged, computed);
            history.add(tap);
        }
    }
}
