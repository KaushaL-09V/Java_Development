import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TrainSystem {
    private Map<String,Station> stations=new HashMap<>();
    private Map<String,Train> trains=new HashMap<>();

    private List<Scheduler> schdeules =new ArrayList<>();

    public void addStations(Station station){
        stations.put(station.getStationId(),station);
    }
    public void addTrain(Train train){
        trains.put(train.getTrainID(),train);
    }
    public void addSchedule(Scheduler scheduler){
        schdeules.add(scheduler);
    }
    public List<Scheduler> findMyTrain(String startStationId,String endStationId){
        List<Scheduler> res=new ArrayList<>();
        for(Scheduler scheduler:schdeules){
            if(scheduler.getStation().getStationId().equals(startStationId)|| scheduler.getStation().getStationId().equals(endStationId));{
                res.add(scheduler);
            }
        }
        return res;
    }
}
