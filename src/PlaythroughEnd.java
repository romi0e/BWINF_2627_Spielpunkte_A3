import java.util.ArrayList;

public class PlaythroughEnd {
    ArrayList<Integer> usedRounds;
    int redundantRound;
    
    public PlaythroughEnd(int redundantRound, ArrayList<Integer> usedRounds){
        this.usedRounds = usedRounds;
        this.redundantRound = redundantRound;
    }

}
