package simulation;
import model.Driver;
import model.Tracks;
import model.Team;
import model.Tire;
import io.CsvReader;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RaceSimulator {
    private static List<Driver> drivers;
    private static List<Team> teams;
    private static List<Tracks> tracks;
    private static List<Tire> tires;

    private Map<String, Map<Integer, Driver>> driverYearMap;
/* 
    private void driverYearMap() {

       driverYearMap = new HashMap<>();
       for (Driver d : drivers) {
        String name = d.getName();
        int year = d.getDriverYear();

        driverYearMap.computeIfAbsent(name, k -> new HashMap<>()).put(year, d);

       }
    }
    */


    public RaceSimulator(String driverData, String teamData, String trackData, String tireData) {
       this.drivers = CsvReader.readDrivers(driverData);
        this.teams = CsvReader.readTeam(teamData);
         this.tracks = CsvReader.readTracks(trackData);
            this.tires = CsvReader.readTires(tireData);

       // driverYearMap();
    }
    // ----------------------------------------------------------
    public double predictTimeSkill(String driverName, String trackName, int year) {
        Driver selectedDriver = null;
        Tracks selectedTrack = null;

        boolean flagdriver = false;
        boolean flagtrack = false;
        for (Driver d : drivers) {
            if((d.getName().equalsIgnoreCase(driverName)) && d.getDriverYear() == year) {
                selectedDriver = d;
                flagdriver = true;
            }
    
        }
        for (Tracks t : tracks) {
            if((t.getName().equalsIgnoreCase(trackName))) {
                selectedTrack = t;
                flagtrack = true;
            }
            
        }
        if ((flagdriver == true && flagtrack == true)) {
            return timeSkillFormula(selectedDriver, selectedTrack, year);
            //System.out.println("Driver or Track not found.");
        } else {
            return -1;
        }
        
        
    }
    public static double timeSkillFormula(Driver driver, Tracks track, int year) {
        
        if (driver.getDriverYear() != year) {
        throw new IllegalArgumentException("Driver data does not match requested year");
    }
        double predictTime = driver.getSkillLevel() * track.getBaseLapTime();
        return predictTime;
    }
    //----------------------------------------------------------
    /* 
    public void testCsvAccess() {
    for (Driver d : drivers) {
        System.out.println(d.getName() + " | Skill: " + d.getSkillLevel());
    }
}
    */
public double predictAllFactors(String driverName, String trackName, String team, int year) {
    //take into account car performance, tire degradation, weather conditions, team
    return 0;
    /*WEATHER:
    Dry: no effect
    damp: 1.065
    wet: 1.15
    heavy rain: 1.25




    lapTime *= driver.getSkill();                 // driver skill
    lapTime *= team.getCarPerformance(track);    // car/team strength
    lapTime *= driver.getTrackModifier(track);   // track preference
    lapTime += tireModel.getDegradation(lap);    // tire wear
    lapTime += pitModel.getPitTimeIfPitLap(lap);// pit stops
    lapTime *= weather.getModifier();            // weather
    lapTime += Math.random() * 0.2;             // small randomness
    */

}

public double racePositions(String trackName, int year) {
    return 0;
}

    public static void main(String[] args) {
    RaceSimulator simulator = new RaceSimulator("src/data/drivers.csv", "src/data/team.csv", "src/data/tracks.csv", "src/data/tires.csv");
    //simulator.testCsvAccess(); 
    System.out.println(simulator.predictTimeSkill("Max Verstappen", "Monaco", 2018));
   System.out.println(simulator.predictTimeSkill("Max Verstappen", "Monaco", 2025));



    //simulator.predictTimeSkill("Lewis Hamilton", "Monza");
}
}
