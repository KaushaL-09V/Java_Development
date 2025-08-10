import com.sun.security.jgss.GSSUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FindMyTrainApp {
    public static void main(String[] args) {
        TrainSystem system=new TrainSystem();


        //Adding new station
        Station station1=new Station("S00334","Agra");
        Station station2=new Station("S00444","Lucknow");

        //Adding new Trains
        Train train1=new Train("12408","Durante Exp.","Express");
        Train train2=new Train("12608","Intercity","Passenger");

        Platform p1=new Platform(1);
        Platform p2=new Platform(2);

        p1.setTrain(train1);
        p2.setTrain(train2);

        List<Platform> platformList=new ArrayList<>();
        platformList.add(p1);
        platformList.add(p2);

        station1.setPlatformList(platformList);

        Scheduler s1=new Scheduler(train1,station1,"9:00 AM","9:05 AM",p1);
        Scheduler s2=new Scheduler(train2,station2,"10:00 AM","10:05 AM",p1);

        system.addStations(station1);
        system.addStations(station2);
        system.addTrain(train1);
        system.addTrain(train2);
        system.addSchedule(s1);
        system.addSchedule(s2);

//      Find out train between Station
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the Source : ");
        String source=sc.nextLine();
        System.out.println("Enter the Destination: ");
        String des=sc.nextLine();

        List<Scheduler> myTrains = system.findMyTrain(source,des);
        System.out.println("Your Trains between "+source+" And "+des);
        Scheduler scheduler=myTrains.get(0);
        Train train=scheduler.getTrain();
        System.out.println(train);

    }
}
