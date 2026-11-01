import java.util.ArrayList;

public class PlaythroughEnd {
    public ArrayList<Integer> usedRounds;
    public int overshoot;
    
    public PlaythroughEnd(int overshoot, ArrayList<Integer> usedRounds){
        this.usedRounds = usedRounds;
        this.overshoot = overshoot;
    }
}
